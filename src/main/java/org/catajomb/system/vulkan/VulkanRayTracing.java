package org.catajomb.system.vulkan;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.LongBuffer;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.Renderable3DWalls;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.KHRAccelerationStructure;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VK11;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkAccelerationStructureBuildGeometryInfoKHR;
import org.lwjgl.vulkan.VkAccelerationStructureBuildRangeInfoKHR;
import org.lwjgl.vulkan.VkAccelerationStructureBuildSizesInfoKHR;
import org.lwjgl.vulkan.VkAccelerationStructureCreateInfoKHR;
import org.lwjgl.vulkan.VkAccelerationStructureDeviceAddressInfoKHR;
import org.lwjgl.vulkan.VkAccelerationStructureGeometryKHR;
import org.lwjgl.vulkan.VkAccelerationStructureInstanceKHR;
import org.lwjgl.vulkan.VkBufferCreateInfo;
import org.lwjgl.vulkan.VkBufferDeviceAddressInfo;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDescriptorPoolCreateInfo;
import org.lwjgl.vulkan.VkDescriptorPoolSize;
import org.lwjgl.vulkan.VkDescriptorSetAllocateInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkMemoryAllocateFlagsInfo;
import org.lwjgl.vulkan.VkMemoryAllocateInfo;
import org.lwjgl.vulkan.VkMemoryBarrier;
import org.lwjgl.vulkan.VkMemoryRequirements;
import org.lwjgl.vulkan.VkPhysicalDevice;
import org.lwjgl.vulkan.VkPhysicalDeviceAccelerationStructurePropertiesKHR;
import org.lwjgl.vulkan.VkPhysicalDeviceMemoryProperties;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties2;
import org.lwjgl.vulkan.VkPipelineLayoutCreateInfo;
import org.lwjgl.vulkan.VkPushConstantRange;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkWriteDescriptorSetAccelerationStructureKHR;

/**
 * Manages hardware-assisted Vulkan Ray Query acceleration structures (BLAS/TLAS),
 * per-frame scene light uniform buffers, and RT descriptor/pipeline layouts.
 */
public final class VulkanRayTracing {
    public static final int MAX_RT_TRIANGLES = 4096;
    public static final int MAX_RT_LIGHTS = 64;
    public static final int RT_UBO_BYTES = 80 + (MAX_RT_LIGHTS * 32) + 32; // 2160 bytes std140
    public static final int RT_WALL_META_STRIDE = 32; // two vec4 per triangle
    public static final int FLOOR_MATERIAL_STONE = 0;
    public static final int FLOOR_MATERIAL_WATER = 1;
    public static final int FLOOR_MATERIAL_GRASS = 2;
    public static final int FLOOR_MATERIAL_DIRT = 3;
    public static final float FOG_DENSITY_OUTDOOR = 0.026f;
    public static final float FOG_DENSITY_INDOOR_WATER = 0.014f;
    public static final float FOG_DENSITY_INDOOR = 0.011f;
    public static final float FOG_SCATTER_OUTDOOR = 0.45f;
    public static final float FOG_SCATTER_INDOOR_WATER = 0.30f;
    public static final float FOG_SCATTER_INDOOR = 0.28f;

    public static float[] computeFogParameters(boolean outdoor, boolean waterLevel) {
        if (outdoor) {
            return new float[] { FOG_DENSITY_OUTDOOR, FOG_SCATTER_OUTDOOR };
        }
        if (waterLevel) {
            return new float[] { FOG_DENSITY_INDOOR_WATER, FOG_SCATTER_INDOOR_WATER };
        }
        return new float[] { FOG_DENSITY_INDOOR, FOG_SCATTER_INDOOR };
    }
    private static final long RT_WALL_META_BUFFER_BYTES = (long) MAX_RT_TRIANGLES * RT_WALL_META_STRIDE;
    private static final int RT_VERTEX_FLOATS = 3;
    private static final int RT_VERTEX_STRIDE = RT_VERTEX_FLOATS * Float.BYTES;
    private static final long RT_VERTEX_BUFFER_BYTES = (long) MAX_RT_TRIANGLES * 3L * RT_VERTEX_STRIDE;

    private VkPhysicalDevice physicalDevice;
    private VkDevice device;
    private int framesInFlight;
    private long scratchAlignment = 256L;

    private long rtDescriptorSetLayout = VK10.VK_NULL_HANDLE;
    private long rtDescriptorPool = VK10.VK_NULL_HANDLE;
    private long rtPipelineLayout = VK10.VK_NULL_HANDLE;
    private long[] rtDescriptorSets = new long[0];

    private long[] vertexBuffers = new long[0];
    private long[] vertexMemories = new long[0];
    private ByteBuffer[] vertexMapped = new ByteBuffer[0];
    private long[] vertexDeviceAddresses = new long[0];

    private long[] instanceBuffers = new long[0];
    private long[] instanceMemories = new long[0];
    private ByteBuffer[] instanceMapped = new ByteBuffer[0];
    private long[] instanceDeviceAddresses = new long[0];

    private long[] blasBuffers = new long[0];
    private long[] blasMemories = new long[0];
    private long[] blas = new long[0];
    private long[] blasDeviceAddresses = new long[0];

    private long[] tlasBuffers = new long[0];
    private long[] tlasMemories = new long[0];
    private long[] tlas = new long[0];

    private long[] scratchBuffers = new long[0];
    private long[] scratchMemories = new long[0];
    private long[] scratchDeviceAddresses = new long[0];

    private long[] uboBuffers = new long[0];
    private long[] uboMemories = new long[0];
    private ByteBuffer[] uboMapped = new ByteBuffer[0];

    private long[] wallMetaBuffers = new long[0];
    private long[] wallMetaMemories = new long[0];
    private ByteBuffer[] wallMetaMapped = new ByteBuffer[0];

    public static float[] computeAverageOpaqueRgb(byte[] rgba, int width, int height) {
        if (rgba == null || width <= 0 || height <= 0 || rgba.length < width * height * 4) {
            return new float[] { 0.55f, 0.50f, 0.45f };
        }
        long rSum = 0;
        long gSum = 0;
        long bSum = 0;
        long count = 0;
        int total = width * height * 4;
        for (int i = 0; i < total; i += 4) {
            int a = rgba[i + 3] & 0xFF;
            if (a > 128) {
                rSum += rgba[i] & 0xFF;
                gSum += rgba[i + 1] & 0xFF;
                bSum += rgba[i + 2] & 0xFF;
                count++;
            }
        }
        if (count == 0) {
            return new float[] { 0.55f, 0.50f, 0.45f };
        }
        float inv = 1.0f / (255.0f * count);
        return new float[] { rSum * inv, gSum * inv, bSum * inv };
    }

    public static int extractWallTriangles(
            Renderable3DWalls walls, float floorZ, float ceilingZ, FloatBuffer dst) {
        return extractWallTrianglesAndMetadata(walls, floorZ, ceilingZ, null, dst, null);
    }

    public static int extractWallTrianglesAndMetadata(
            Renderable3DWalls walls,
            float floorZ,
            float ceilingZ,
            Map<Integer, float[]> textureAvgColors,
            FloatBuffer vertexDst,
            ByteBuffer metaDst) {
        int triCount = 0;
        float wallHeight = Math.abs(floorZ - ceilingZ);
        float[] defaultColor = { 0.55f, 0.50f, 0.45f };
        if (walls != null) {
            for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry
                    : walls.getTextureToWallsMap().entrySet()) {
                int texId = entry.getKey();
                float[] avg = (textureAvgColors != null)
                        ? textureAvgColors.getOrDefault(texId, defaultColor)
                        : defaultColor;
                float seed = (texId & 0xFF) / 255.0f;
                for (Renderable3DWalls.WallCoordinate c : entry.getValue()) {
                    if (triCount + 2 > MAX_RT_TRIANGLES) {
                        return triCount;
                    }
                    float x1 = c.x1();
                    float y1 = c.y1();
                    float x2 = c.x2();
                    float y2 = c.y2();
                    float dx = x2 - x1;
                    float dy = y2 - y1;
                    float nx = dy;
                    float ny = -dx;
                    float len = (float) Math.sqrt(nx * nx + ny * ny);
                    if (len > 1e-4f) {
                        nx /= len;
                        ny /= len;
                    }
                    // Triangle 1: (x1, y1, floorZ), (x2, y2, floorZ), (x2, y2, ceilingZ)
                    vertexDst.put(x1).put(y1).put(floorZ);
                    vertexDst.put(x2).put(y2).put(floorZ);
                    vertexDst.put(x2).put(y2).put(ceilingZ);
                    // Triangle 2: (x1, y1, floorZ), (x2, y2, ceilingZ), (x1, y1, ceilingZ)
                    vertexDst.put(x1).put(y1).put(floorZ);
                    vertexDst.put(x2).put(y2).put(ceilingZ);
                    vertexDst.put(x1).put(y1).put(ceilingZ);

                    if (metaDst != null) {
                        writeWallMeta(metaDst, triCount, avg, seed, nx, ny, wallHeight);
                        writeWallMeta(metaDst, triCount + 1, avg, seed, nx, ny, wallHeight);
                    }
                    triCount += 2;
                }
            }
        }
        if (triCount == 0) {
            // Ensure BLAS build always has at least 1 primitive.
            vertexDst.put(1e6f).put(1e6f).put(1e6f);
            vertexDst.put(1e6f + 0.001f).put(1e6f).put(1e6f);
            vertexDst.put(1e6f).put(1e6f + 0.001f).put(1e6f);
            if (metaDst != null) {
                writeWallMeta(metaDst, 0, defaultColor, 0.0f, 0.0f, -1.0f, wallHeight);
            }
            return 1;
        }
        return triCount;
    }

    private static void writeWallMeta(
            ByteBuffer metaDst, int triIndex, float[] avgRgb, float seed, float nx, float ny, float wallHeight) {
        int base = triIndex * RT_WALL_META_STRIDE;
        metaDst.putFloat(base, avgRgb[0]);
        metaDst.putFloat(base + 4, avgRgb[1]);
        metaDst.putFloat(base + 8, avgRgb[2]);
        metaDst.putFloat(base + 12, seed);
        metaDst.putFloat(base + 16, nx);
        metaDst.putFloat(base + 20, ny);
        metaDst.putFloat(base + 24, 0.0f);
        metaDst.putFloat(base + 28, wallHeight);
    }

    public static int classifyFloorMaterial(int floorColor, boolean isWaterLevel) {
        if (isWaterLevel
                || floorColor == EgaColor.EGA_BLUE
                || floorColor == EgaColor.EGA_BRIGHT_BLUE
                || floorColor == EgaColor.EGA_CYAN) {
            return FLOOR_MATERIAL_WATER;
        }
        if (floorColor == EgaColor.EGA_GREEN || floorColor == EgaColor.EGA_BRIGHT_GREEN) {
            return FLOOR_MATERIAL_GRASS;
        }
        if (floorColor == EgaColor.EGA_BROWN) {
            return FLOOR_MATERIAL_DIRT;
        }
        return FLOOR_MATERIAL_STONE;
    }

    public static void packSceneUniformData(Renderable3DScene scene, ByteBuffer dst) {
        packSceneUniformData(scene, dst, 0);
    }

    public static void packSceneUniformData(Renderable3DScene scene, ByteBuffer dst, int frameIndex) {
        // cameraPosFlags (offset 0, 16 bytes)
        dst.putFloat(0, scene.getCameraX());
        dst.putFloat(4, scene.getCameraY());
        dst.putFloat(8, DynamicLight.PLAYER_Z);
        dst.putFloat(12, scene.getDepthShading() ? 1.0f : 0.0f);

        List<DynamicLight> lights = scene.getDynamicLights();
        int count = Math.min(lights.size(), MAX_RT_LIGHTS);

        // sceneParams (offset 16, 16 bytes)
        dst.putFloat(16, (float) count);
        dst.putFloat(20, scene.getDynamicLighting() ? 1.0f : 0.0f);
        dst.putFloat(24, scene.getWallHeight());
        dst.putFloat(28, scene.getTimeSeconds());

        // rtFeatureParams (offset 32, 16 bytes)
        dst.putFloat(32, scene.getRtReflections() ? 1.0f : 0.0f);
        dst.putFloat(36, scene.getSurfaceRelief() ? 1.0f : 0.0f);
        dst.putFloat(40, scene.isWaterLevel() ? 1.0f : 0.0f);
        dst.putFloat(44, scene.getCeilingZ());

        // ceilingColor (offset 48, 16 bytes)
        EgaColor.RgbColor ceilRgb = EgaColor.egaToRgb(scene.get3DTiles().getCeilingColor());
        dst.putFloat(48, ceilRgb.red() / 255.0f);
        dst.putFloat(52, ceilRgb.green() / 255.0f);
        dst.putFloat(56, ceilRgb.blue() / 255.0f);
        dst.putFloat(60, scene.get3DTiles().isOnlyFloor() ? 1.0f : 0.0f);

        // fogParams (offset 64, 16 bytes)
        int floorMaterial = classifyFloorMaterial(scene.get3DTiles().getFloorColor(), scene.isWaterLevel());
        float[] fog = computeFogParameters(scene.isOutdoorLevel(), scene.isWaterLevel());
        dst.putFloat(64, scene.getVolumetricFog() ? 1.0f : 0.0f);
        dst.putFloat(68, fog[0]);
        dst.putFloat(72, fog[1]);
        dst.putFloat(76, (float) floorMaterial);

        // lights[i] (offset 80 + i * 32)
        for (int i = 0; i < count; i++) {
            DynamicLight l = lights.get(i);
            int base = 80 + (i * 32);
            dst.putFloat(base, l.x());
            dst.putFloat(base + 4, l.y());
            dst.putFloat(base + 8, l.z());
            dst.putFloat(base + 12, l.radius());
            dst.putFloat(base + 16, l.red());
            dst.putFloat(base + 20, l.green());
            dst.putFloat(base + 24, l.blue());
            dst.putFloat(base + 28, l.intensity());
        }

        // floorColorFrame (offset 2128, 16 bytes)
        EgaColor.RgbColor floorRgb = EgaColor.egaToRgb(scene.get3DTiles().getFloorColor());
        dst.putFloat(2128, floorRgb.red() / 255.0f);
        dst.putFloat(2132, floorRgb.green() / 255.0f);
        dst.putFloat(2136, floorRgb.blue() / 255.0f);
        dst.putFloat(2140, (float) (frameIndex & 0xFFFF));

        // ptParams (offset 2144, 16 bytes)
        float skyEmission = VulkanPathTracing.computeSkyEmissionStrength(
                scene.get3DTiles().getCeilingColor(), scene.get3DTiles().getFloorColor());
        dst.putFloat(2144, scene.getPathTracing() ? 1.0f : 0.0f);
        dst.putFloat(2148, 3.0f);
        dst.putFloat(2152, 2.0f);
        dst.putFloat(2156, skyEmission);
    }

    public void init(
            VkPhysicalDevice physicalDevice,
            VkDevice device,
            long textureDescriptorSetLayout,
            int framesInFlight) {
        this.physicalDevice = physicalDevice;
        this.device = device;
        this.framesInFlight = framesInFlight;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPhysicalDeviceAccelerationStructurePropertiesKHR asProps =
                    VkPhysicalDeviceAccelerationStructurePropertiesKHR.calloc(stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_ACCELERATION_STRUCTURE_PROPERTIES_KHR);
            VkPhysicalDeviceProperties2 props2 = VkPhysicalDeviceProperties2.calloc(stack)
                    .sType(VK11.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PROPERTIES_2)
                    .pNext(asProps.address());
            VK11.vkGetPhysicalDeviceProperties2(physicalDevice, props2);
            scratchAlignment = Math.max(256L, asProps.minAccelerationStructureScratchOffsetAlignment());

            createDescriptorSetLayoutAndPipelineLayout(textureDescriptorSetLayout, stack);

            long blasSize;
            long blasScratchSize;
            long tlasSize;
            long tlasScratchSize;

            // Query max BLAS build sizes
            VkAccelerationStructureGeometryKHR.Buffer blasGeom = VkAccelerationStructureGeometryKHR.calloc(1, stack)
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_KHR)
                    .geometryType(KHRAccelerationStructure.VK_GEOMETRY_TYPE_TRIANGLES_KHR)
                    .flags(KHRAccelerationStructure.VK_GEOMETRY_OPAQUE_BIT_KHR);
            blasGeom.geometry().triangles()
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_TRIANGLES_DATA_KHR)
                    .vertexFormat(VK10.VK_FORMAT_R32G32B32_SFLOAT)
                    .vertexStride(RT_VERTEX_STRIDE)
                    .maxVertex(MAX_RT_TRIANGLES * 3 - 1)
                    .indexType(KHRAccelerationStructure.VK_INDEX_TYPE_NONE_KHR);

            VkAccelerationStructureBuildGeometryInfoKHR blasBuildInfo =
                    VkAccelerationStructureBuildGeometryInfoKHR.calloc(stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_GEOMETRY_INFO_KHR)
                            .type(KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_BOTTOM_LEVEL_KHR)
                            .flags(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_PREFER_FAST_BUILD_BIT_KHR)
                            .geometryCount(1)
                            .pGeometries(blasGeom);
            VkAccelerationStructureBuildSizesInfoKHR blasSizes =
                    VkAccelerationStructureBuildSizesInfoKHR.calloc(stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_SIZES_INFO_KHR);
            KHRAccelerationStructure.vkGetAccelerationStructureBuildSizesKHR(
                    device,
                    KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_BUILD_TYPE_DEVICE_KHR,
                    blasBuildInfo,
                    stack.ints(MAX_RT_TRIANGLES),
                    blasSizes);
            blasSize = blasSizes.accelerationStructureSize();
            blasScratchSize = blasSizes.buildScratchSize();

            // Query max TLAS build sizes
            VkAccelerationStructureGeometryKHR.Buffer tlasGeom = VkAccelerationStructureGeometryKHR.calloc(1, stack)
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_KHR)
                    .geometryType(KHRAccelerationStructure.VK_GEOMETRY_TYPE_INSTANCES_KHR)
                    .flags(KHRAccelerationStructure.VK_GEOMETRY_OPAQUE_BIT_KHR);
            tlasGeom.geometry().instances()
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_INSTANCES_DATA_KHR)
                    .arrayOfPointers(false);

            VkAccelerationStructureBuildGeometryInfoKHR tlasBuildInfo =
                    VkAccelerationStructureBuildGeometryInfoKHR.calloc(stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_GEOMETRY_INFO_KHR)
                            .type(KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_TOP_LEVEL_KHR)
                            .flags(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_PREFER_FAST_BUILD_BIT_KHR)
                            .geometryCount(1)
                            .pGeometries(tlasGeom);
            VkAccelerationStructureBuildSizesInfoKHR tlasSizes =
                    VkAccelerationStructureBuildSizesInfoKHR.calloc(stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_SIZES_INFO_KHR);
            KHRAccelerationStructure.vkGetAccelerationStructureBuildSizesKHR(
                    device,
                    KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_BUILD_TYPE_DEVICE_KHR,
                    tlasBuildInfo,
                    stack.ints(1),
                    tlasSizes);
            tlasSize = tlasSizes.accelerationStructureSize();
            tlasScratchSize = tlasSizes.buildScratchSize();

            long scratchAllocSize = Math.max(blasScratchSize, tlasScratchSize) + scratchAlignment;

            rtDescriptorSets = new long[framesInFlight];
            vertexBuffers = new long[framesInFlight];
            vertexMemories = new long[framesInFlight];
            vertexMapped = new ByteBuffer[framesInFlight];
            vertexDeviceAddresses = new long[framesInFlight];
            instanceBuffers = new long[framesInFlight];
            instanceMemories = new long[framesInFlight];
            instanceMapped = new ByteBuffer[framesInFlight];
            instanceDeviceAddresses = new long[framesInFlight];
            blasBuffers = new long[framesInFlight];
            blasMemories = new long[framesInFlight];
            blas = new long[framesInFlight];
            blasDeviceAddresses = new long[framesInFlight];
            tlasBuffers = new long[framesInFlight];
            tlasMemories = new long[framesInFlight];
            tlas = new long[framesInFlight];
            scratchBuffers = new long[framesInFlight];
            scratchMemories = new long[framesInFlight];
            scratchDeviceAddresses = new long[framesInFlight];
            uboBuffers = new long[framesInFlight];
            uboMemories = new long[framesInFlight];
            uboMapped = new ByteBuffer[framesInFlight];
            wallMetaBuffers = new long[framesInFlight];
            wallMetaMemories = new long[framesInFlight];
            wallMetaMapped = new ByteBuffer[framesInFlight];

            int hostMem = VK10.VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT | VK10.VK_MEMORY_PROPERTY_HOST_COHERENT_BIT;
            int inputUsage = VK12.VK_BUFFER_USAGE_SHADER_DEVICE_ADDRESS_BIT
                    | KHRAccelerationStructure.VK_BUFFER_USAGE_ACCELERATION_STRUCTURE_BUILD_INPUT_READ_ONLY_BIT_KHR;
            int asUsage = VK12.VK_BUFFER_USAGE_SHADER_DEVICE_ADDRESS_BIT
                    | KHRAccelerationStructure.VK_BUFFER_USAGE_ACCELERATION_STRUCTURE_STORAGE_BIT_KHR;
            int scratchUsage = VK12.VK_BUFFER_USAGE_SHADER_DEVICE_ADDRESS_BIT
                    | VK10.VK_BUFFER_USAGE_STORAGE_BUFFER_BIT;

            for (int i = 0; i < framesInFlight; i++) {
                long[] buf = new long[1];
                long[] mem = new long[1];

                // Vertex buffer for BLAS
                createBufferWithFlags(RT_VERTEX_BUFFER_BYTES, inputUsage, hostMem, true, buf, mem, stack);
                vertexBuffers[i] = buf[0];
                vertexMemories[i] = mem[0];
                vertexMapped[i] = mapBuffer(vertexMemories[i], RT_VERTEX_BUFFER_BYTES, stack);
                vertexDeviceAddresses[i] = getBufferDeviceAddress(vertexBuffers[i], stack);

                // Instance buffer for TLAS
                createBufferWithFlags(VkAccelerationStructureInstanceKHR.SIZEOF, inputUsage, hostMem, true, buf, mem, stack);
                instanceBuffers[i] = buf[0];
                instanceMemories[i] = mem[0];
                instanceMapped[i] = mapBuffer(instanceMemories[i], VkAccelerationStructureInstanceKHR.SIZEOF, stack);
                instanceDeviceAddresses[i] = getBufferDeviceAddress(instanceBuffers[i], stack);

                // BLAS backing buffer + handle
                createBufferWithFlags(blasSize, asUsage, VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT, true, buf, mem, stack);
                blasBuffers[i] = buf[0];
                blasMemories[i] = mem[0];
                blas[i] = createAccelerationStructure(
                        blasBuffers[i], blasSize,
                        KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_BOTTOM_LEVEL_KHR, stack);
                blasDeviceAddresses[i] = getAccelerationStructureDeviceAddress(blas[i], stack);

                // Write identity instance referencing BLAS
                VkAccelerationStructureInstanceKHR inst = new VkAccelerationStructureInstanceKHR(instanceMapped[i]);
                inst.clear();
                inst.transform().matrix(stack.floats(
                        1.0f, 0.0f, 0.0f, 0.0f,
                        0.0f, 1.0f, 0.0f, 0.0f,
                        0.0f, 0.0f, 1.0f, 0.0f));
                inst.instanceCustomIndex(0);
                inst.mask(0xFF);
                inst.flags(KHRAccelerationStructure.VK_GEOMETRY_INSTANCE_TRIANGLE_FACING_CULL_DISABLE_BIT_KHR);
                inst.accelerationStructureReference(blasDeviceAddresses[i]);

                // TLAS backing buffer + handle
                createBufferWithFlags(tlasSize, asUsage, VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT, true, buf, mem, stack);
                tlasBuffers[i] = buf[0];
                tlasMemories[i] = mem[0];
                tlas[i] = createAccelerationStructure(
                        tlasBuffers[i], tlasSize,
                        KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_TOP_LEVEL_KHR, stack);

                // Aligned scratch buffer
                createBufferWithFlags(scratchAllocSize, scratchUsage, VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT,
                        true, buf, mem, stack);
                scratchBuffers[i] = buf[0];
                scratchMemories[i] = mem[0];
                long rawScratchAddr = getBufferDeviceAddress(scratchBuffers[i], stack);
                scratchDeviceAddresses[i] = alignUp(rawScratchAddr, scratchAlignment);

                // Scene light UBO
                createBufferWithFlags(RT_UBO_BYTES, VK10.VK_BUFFER_USAGE_UNIFORM_BUFFER_BIT, hostMem,
                        false, buf, mem, stack);
                uboBuffers[i] = buf[0];
                uboMemories[i] = mem[0];
                uboMapped[i] = mapBuffer(uboMemories[i], RT_UBO_BYTES, stack);

                // Wall metadata SSBO (for raytraced reflections)
                createBufferWithFlags(RT_WALL_META_BUFFER_BYTES, VK10.VK_BUFFER_USAGE_STORAGE_BUFFER_BIT, hostMem,
                        false, buf, mem, stack);
                wallMetaBuffers[i] = buf[0];
                wallMetaMemories[i] = mem[0];
                wallMetaMapped[i] = mapBuffer(wallMetaMemories[i], RT_WALL_META_BUFFER_BYTES, stack);

                // Allocate & update Set 1 descriptor set
                rtDescriptorSets[i] = allocateAndUpdateRtDescriptorSet(
                        tlas[i], uboBuffers[i], wallMetaBuffers[i], stack);
            }
        }
    }

    public long getPipelineLayout() {
        return rtPipelineLayout;
    }

    public long getDescriptorSetLayout() {
        return rtDescriptorSetLayout;
    }

    public long getDescriptorSet(int frameIndex) {
        return rtDescriptorSets[frameIndex];
    }

    public void recordBuild(VkCommandBuffer cmd, int frameIndex, Renderable3DScene scene) {
        recordBuild(cmd, frameIndex, scene, null, 0);
    }

    public void recordBuild(
            VkCommandBuffer cmd, int frameIndex, Renderable3DScene scene, Map<Integer, float[]> textureAvgColors) {
        recordBuild(cmd, frameIndex, scene, textureAvgColors, 0);
    }

    public void recordBuild(
            VkCommandBuffer cmd,
            int frameIndex,
            Renderable3DScene scene,
            Map<Integer, float[]> textureAvgColors,
            int ptFrameCounter) {
        FloatBuffer vtxFloats = vertexMapped[frameIndex].asFloatBuffer();
        vtxFloats.clear();
        int triCount = extractWallTrianglesAndMetadata(
                scene.getWalls(), DynamicLight.FLOOR_Z, scene.getCeilingZ(),
                textureAvgColors, vtxFloats, wallMetaMapped[frameIndex]);
        packSceneUniformData(scene, uboMapped[frameIndex], ptFrameCounter);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            // 1. Build BLAS from wall triangles
            VkAccelerationStructureGeometryKHR.Buffer blasGeom = VkAccelerationStructureGeometryKHR.calloc(1, stack)
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_KHR)
                    .geometryType(KHRAccelerationStructure.VK_GEOMETRY_TYPE_TRIANGLES_KHR)
                    .flags(KHRAccelerationStructure.VK_GEOMETRY_OPAQUE_BIT_KHR);
            blasGeom.geometry().triangles()
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_TRIANGLES_DATA_KHR)
                    .vertexFormat(VK10.VK_FORMAT_R32G32B32_SFLOAT)
                    .vertexStride(RT_VERTEX_STRIDE)
                    .maxVertex(triCount * 3 - 1)
                    .indexType(KHRAccelerationStructure.VK_INDEX_TYPE_NONE_KHR)
                    .vertexData(d -> d.deviceAddress(vertexDeviceAddresses[frameIndex]));

            VkAccelerationStructureBuildGeometryInfoKHR.Buffer blasInfo =
                    VkAccelerationStructureBuildGeometryInfoKHR.calloc(1, stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_GEOMETRY_INFO_KHR)
                            .type(KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_BOTTOM_LEVEL_KHR)
                            .flags(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_PREFER_FAST_BUILD_BIT_KHR)
                            .mode(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_MODE_BUILD_KHR)
                            .dstAccelerationStructure(blas[frameIndex])
                            .geometryCount(1)
                            .pGeometries(blasGeom)
                            .scratchData(d -> d.deviceAddress(scratchDeviceAddresses[frameIndex]));

            VkAccelerationStructureBuildRangeInfoKHR.Buffer blasRange =
                    VkAccelerationStructureBuildRangeInfoKHR.calloc(1, stack)
                            .primitiveCount(triCount);
            PointerBuffer pBlasRanges = stack.pointers(blasRange.address());
            KHRAccelerationStructure.vkCmdBuildAccelerationStructuresKHR(cmd, blasInfo, pBlasRanges);

            // Barrier: BLAS write -> TLAS build read
            VkMemoryBarrier.Buffer blasToTlas = VkMemoryBarrier.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_BARRIER)
                    .srcAccessMask(KHRAccelerationStructure.VK_ACCESS_ACCELERATION_STRUCTURE_WRITE_BIT_KHR)
                    .dstAccessMask(KHRAccelerationStructure.VK_ACCESS_ACCELERATION_STRUCTURE_READ_BIT_KHR);
            VK10.vkCmdPipelineBarrier(cmd,
                    KHRAccelerationStructure.VK_PIPELINE_STAGE_ACCELERATION_STRUCTURE_BUILD_BIT_KHR,
                    KHRAccelerationStructure.VK_PIPELINE_STAGE_ACCELERATION_STRUCTURE_BUILD_BIT_KHR,
                    0, blasToTlas, null, null);

            // 2. Build TLAS referencing the single BLAS instance
            VkAccelerationStructureGeometryKHR.Buffer tlasGeom = VkAccelerationStructureGeometryKHR.calloc(1, stack)
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_KHR)
                    .geometryType(KHRAccelerationStructure.VK_GEOMETRY_TYPE_INSTANCES_KHR)
                    .flags(KHRAccelerationStructure.VK_GEOMETRY_OPAQUE_BIT_KHR);
            tlasGeom.geometry().instances()
                    .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_GEOMETRY_INSTANCES_DATA_KHR)
                    .arrayOfPointers(false)
                    .data(d -> d.deviceAddress(instanceDeviceAddresses[frameIndex]));

            VkAccelerationStructureBuildGeometryInfoKHR.Buffer tlasInfo =
                    VkAccelerationStructureBuildGeometryInfoKHR.calloc(1, stack)
                            .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_BUILD_GEOMETRY_INFO_KHR)
                            .type(KHRAccelerationStructure.VK_ACCELERATION_STRUCTURE_TYPE_TOP_LEVEL_KHR)
                            .flags(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_PREFER_FAST_BUILD_BIT_KHR)
                            .mode(KHRAccelerationStructure.VK_BUILD_ACCELERATION_STRUCTURE_MODE_BUILD_KHR)
                            .dstAccelerationStructure(tlas[frameIndex])
                            .geometryCount(1)
                            .pGeometries(tlasGeom)
                            .scratchData(d -> d.deviceAddress(scratchDeviceAddresses[frameIndex]));

            VkAccelerationStructureBuildRangeInfoKHR.Buffer tlasRange =
                    VkAccelerationStructureBuildRangeInfoKHR.calloc(1, stack)
                            .primitiveCount(1);
            PointerBuffer pTlasRanges = stack.pointers(tlasRange.address());
            KHRAccelerationStructure.vkCmdBuildAccelerationStructuresKHR(cmd, tlasInfo, pTlasRanges);

            // Barrier: TLAS write -> fragment shader ray query read
            VkMemoryBarrier.Buffer tlasToFrag = VkMemoryBarrier.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_BARRIER)
                    .srcAccessMask(KHRAccelerationStructure.VK_ACCESS_ACCELERATION_STRUCTURE_WRITE_BIT_KHR)
                    .dstAccessMask(KHRAccelerationStructure.VK_ACCESS_ACCELERATION_STRUCTURE_READ_BIT_KHR);
            VK10.vkCmdPipelineBarrier(cmd,
                    KHRAccelerationStructure.VK_PIPELINE_STAGE_ACCELERATION_STRUCTURE_BUILD_BIT_KHR,
                    VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT,
                    0, tlasToFrag, null, null);
        }
    }

    public void destroy() {
        if (device == null) {
            return;
        }
        for (int i = 0; i < tlas.length; i++) {
            if (tlas[i] != VK10.VK_NULL_HANDLE) {
                KHRAccelerationStructure.vkDestroyAccelerationStructureKHR(device, tlas[i], null);
            }
            if (blas[i] != VK10.VK_NULL_HANDLE) {
                KHRAccelerationStructure.vkDestroyAccelerationStructureKHR(device, blas[i], null);
            }
            destroyBuffer(tlasBuffers[i], tlasMemories[i], false);
            destroyBuffer(blasBuffers[i], blasMemories[i], false);
            destroyBuffer(scratchBuffers[i], scratchMemories[i], false);
            destroyBuffer(instanceBuffers[i], instanceMemories[i], true);
            destroyBuffer(vertexBuffers[i], vertexMemories[i], true);
            destroyBuffer(uboBuffers[i], uboMemories[i], true);
            destroyBuffer(wallMetaBuffers[i], wallMetaMemories[i], true);
        }
        if (rtPipelineLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipelineLayout(device, rtPipelineLayout, null);
            rtPipelineLayout = VK10.VK_NULL_HANDLE;
        }
        if (rtDescriptorPool != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorPool(device, rtDescriptorPool, null);
            rtDescriptorPool = VK10.VK_NULL_HANDLE;
        }
        if (rtDescriptorSetLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorSetLayout(device, rtDescriptorSetLayout, null);
            rtDescriptorSetLayout = VK10.VK_NULL_HANDLE;
        }
        tlas = new long[0];
        blas = new long[0];
        device = null;
    }

    private void createDescriptorSetLayoutAndPipelineLayout(long textureDescriptorSetLayout, MemoryStack stack) {
        VkDescriptorSetLayoutBinding.Buffer bindings = VkDescriptorSetLayoutBinding.calloc(3, stack);
        bindings.get(0)
                .binding(0)
                .descriptorType(KHRAccelerationStructure.VK_DESCRIPTOR_TYPE_ACCELERATION_STRUCTURE_KHR)
                .descriptorCount(1)
                .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT);
        bindings.get(1)
                .binding(1)
                .descriptorType(VK10.VK_DESCRIPTOR_TYPE_UNIFORM_BUFFER)
                .descriptorCount(1)
                .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT);
        bindings.get(2)
                .binding(2)
                .descriptorType(VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER)
                .descriptorCount(1)
                .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT);

        VkDescriptorSetLayoutCreateInfo layoutInfo = VkDescriptorSetLayoutCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_LAYOUT_CREATE_INFO)
                .pBindings(bindings);
        LongBuffer pLayout = stack.mallocLong(1);
        checkVk(VK10.vkCreateDescriptorSetLayout(device, layoutInfo, null, pLayout),
                "vkCreateDescriptorSetLayout(RT)");
        rtDescriptorSetLayout = pLayout.get(0);

        VkDescriptorPoolSize.Buffer poolSizes = VkDescriptorPoolSize.calloc(3, stack);
        poolSizes.get(0)
                .type(KHRAccelerationStructure.VK_DESCRIPTOR_TYPE_ACCELERATION_STRUCTURE_KHR)
                .descriptorCount(framesInFlight);
        poolSizes.get(1)
                .type(VK10.VK_DESCRIPTOR_TYPE_UNIFORM_BUFFER)
                .descriptorCount(framesInFlight);
        poolSizes.get(2)
                .type(VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER)
                .descriptorCount(framesInFlight);
        VkDescriptorPoolCreateInfo poolInfo = VkDescriptorPoolCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_POOL_CREATE_INFO)
                .pPoolSizes(poolSizes)
                .maxSets(framesInFlight);
        LongBuffer pPool = stack.mallocLong(1);
        checkVk(VK10.vkCreateDescriptorPool(device, poolInfo, null, pPool), "vkCreateDescriptorPool(RT)");
        rtDescriptorPool = pPool.get(0);

        VkPushConstantRange.Buffer pushRange = VkPushConstantRange.calloc(1, stack)
                .stageFlags(VK10.VK_SHADER_STAGE_VERTEX_BIT)
                .offset(0)
                .size(64);
        VkPipelineLayoutCreateInfo plInfo = VkPipelineLayoutCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO)
                .pSetLayouts(stack.longs(textureDescriptorSetLayout, rtDescriptorSetLayout))
                .pPushConstantRanges(pushRange);
        LongBuffer pPl = stack.mallocLong(1);
        checkVk(VK10.vkCreatePipelineLayout(device, plInfo, null, pPl), "vkCreatePipelineLayout(RT)");
        rtPipelineLayout = pPl.get(0);
    }

    private long allocateAndUpdateRtDescriptorSet(
            long tlasHandle, long uboBuffer, long wallMetaBuffer, MemoryStack stack) {
        VkDescriptorSetAllocateInfo allocInfo = VkDescriptorSetAllocateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_ALLOCATE_INFO)
                .descriptorPool(rtDescriptorPool)
                .pSetLayouts(stack.longs(rtDescriptorSetLayout));
        LongBuffer pSet = stack.mallocLong(1);
        checkVk(VK10.vkAllocateDescriptorSets(device, allocInfo, pSet), "vkAllocateDescriptorSets(RT)");
        long set = pSet.get(0);

        VkWriteDescriptorSetAccelerationStructureKHR asWrite =
                VkWriteDescriptorSetAccelerationStructureKHR.calloc(stack)
                        .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET_ACCELERATION_STRUCTURE_KHR)
                        .pAccelerationStructures(stack.longs(tlasHandle));
        VkDescriptorBufferInfo.Buffer uboInfo = VkDescriptorBufferInfo.calloc(1, stack)
                .buffer(uboBuffer)
                .offset(0)
                .range(RT_UBO_BYTES);
        VkDescriptorBufferInfo.Buffer metaInfo = VkDescriptorBufferInfo.calloc(1, stack)
                .buffer(wallMetaBuffer)
                .offset(0)
                .range(RT_WALL_META_BUFFER_BYTES);

        VkWriteDescriptorSet.Buffer writes = VkWriteDescriptorSet.calloc(3, stack);
        writes.get(0)
                .sType(VK10.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET)
                .pNext(asWrite.address())
                .dstSet(set)
                .dstBinding(0)
                .descriptorCount(1)
                .descriptorType(KHRAccelerationStructure.VK_DESCRIPTOR_TYPE_ACCELERATION_STRUCTURE_KHR);
        writes.get(1)
                .sType(VK10.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET)
                .dstSet(set)
                .dstBinding(1)
                .descriptorCount(1)
                .descriptorType(VK10.VK_DESCRIPTOR_TYPE_UNIFORM_BUFFER)
                .pBufferInfo(uboInfo);
        writes.get(2)
                .sType(VK10.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET)
                .dstSet(set)
                .dstBinding(2)
                .descriptorCount(1)
                .descriptorType(VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER)
                .pBufferInfo(metaInfo);
        VK10.vkUpdateDescriptorSets(device, writes, null);
        return set;
    }

    private long createAccelerationStructure(long buffer, long size, int type, MemoryStack stack) {
        VkAccelerationStructureCreateInfoKHR info = VkAccelerationStructureCreateInfoKHR.calloc(stack)
                .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_CREATE_INFO_KHR)
                .buffer(buffer)
                .size(size)
                .type(type);
        LongBuffer pAs = stack.mallocLong(1);
        checkVk(KHRAccelerationStructure.vkCreateAccelerationStructureKHR(device, info, null, pAs),
                "vkCreateAccelerationStructureKHR");
        return pAs.get(0);
    }

    private long getAccelerationStructureDeviceAddress(long asHandle, MemoryStack stack) {
        VkAccelerationStructureDeviceAddressInfoKHR info = VkAccelerationStructureDeviceAddressInfoKHR.calloc(stack)
                .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_ACCELERATION_STRUCTURE_DEVICE_ADDRESS_INFO_KHR)
                .accelerationStructure(asHandle);
        return KHRAccelerationStructure.vkGetAccelerationStructureDeviceAddressKHR(device, info);
    }

    private long getBufferDeviceAddress(long buffer, MemoryStack stack) {
        VkBufferDeviceAddressInfo info = VkBufferDeviceAddressInfo.calloc(stack)
                .sType(VK12.VK_STRUCTURE_TYPE_BUFFER_DEVICE_ADDRESS_INFO)
                .buffer(buffer);
        return VK12.vkGetBufferDeviceAddress(device, info);
    }

    private ByteBuffer mapBuffer(long memory, long size, MemoryStack stack) {
        PointerBuffer ppData = stack.mallocPointer(1);
        checkVk(VK10.vkMapMemory(device, memory, 0, size, 0, ppData), "vkMapMemory(RT)");
        return ppData.getByteBuffer(0, (int) size);
    }

    private void createBufferWithFlags(
            long size, int usage, int properties, boolean deviceAddress,
            long[] outBuffer, long[] outMemory, MemoryStack stack) {
        VkBufferCreateInfo bufInfo = VkBufferCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_BUFFER_CREATE_INFO)
                .size(size)
                .usage(usage)
                .sharingMode(VK10.VK_SHARING_MODE_EXCLUSIVE);
        LongBuffer pBuf = stack.mallocLong(1);
        checkVk(VK10.vkCreateBuffer(device, bufInfo, null, pBuf), "vkCreateBuffer(RT)");
        outBuffer[0] = pBuf.get(0);

        VkMemoryRequirements req = VkMemoryRequirements.calloc(stack);
        VK10.vkGetBufferMemoryRequirements(device, outBuffer[0], req);

        VkMemoryAllocateInfo allocInfo = VkMemoryAllocateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO)
                .allocationSize(req.size())
                .memoryTypeIndex(findMemoryType(req.memoryTypeBits(), properties, stack));
        if (deviceAddress) {
            VkMemoryAllocateFlagsInfo flagsInfo = VkMemoryAllocateFlagsInfo.calloc(stack)
                    .sType(VK11.VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_FLAGS_INFO)
                    .flags(VK12.VK_MEMORY_ALLOCATE_DEVICE_ADDRESS_BIT);
            allocInfo.pNext(flagsInfo.address());
        }
        LongBuffer pMem = stack.mallocLong(1);
        checkVk(VK10.vkAllocateMemory(device, allocInfo, null, pMem), "vkAllocateMemory(RT)");
        outMemory[0] = pMem.get(0);
        checkVk(VK10.vkBindBufferMemory(device, outBuffer[0], outMemory[0], 0), "vkBindBufferMemory(RT)");
    }

    private void destroyBuffer(long buffer, long memory, boolean mapped) {
        if (buffer != VK10.VK_NULL_HANDLE) {
            if (mapped && memory != VK10.VK_NULL_HANDLE) {
                VK10.vkUnmapMemory(device, memory);
            }
            VK10.vkDestroyBuffer(device, buffer, null);
        }
        if (memory != VK10.VK_NULL_HANDLE) {
            VK10.vkFreeMemory(device, memory, null);
        }
    }

    private int findMemoryType(int typeFilter, int properties, MemoryStack stack) {
        VkPhysicalDeviceMemoryProperties memProps = VkPhysicalDeviceMemoryProperties.calloc(stack);
        VK10.vkGetPhysicalDeviceMemoryProperties(physicalDevice, memProps);
        for (int i = 0; i < memProps.memoryTypeCount(); i++) {
            if ((typeFilter & (1 << i)) != 0
                    && (memProps.memoryTypes(i).propertyFlags() & properties) == properties) {
                return i;
            }
        }
        throw new IllegalStateException("Failed to find suitable Vulkan memory type for RT buffer");
    }

    private static long alignUp(long value, long alignment) {
        return (value + alignment - 1L) & ~(alignment - 1L);
    }

    private static void checkVk(int result, String operation) {
        if (result != VK10.VK_SUCCESS) {
            throw new IllegalStateException("Vulkan RT call failed: " + operation + " (code=" + result + ")");
        }
    }
}
