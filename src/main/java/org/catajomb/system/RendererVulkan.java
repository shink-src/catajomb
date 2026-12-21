package org.catajomb.system;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.ExplosionEffect;
import org.catajomb.engine.ExplosionTextureGenerator;
import org.catajomb.engine.Font;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Logging;
import org.catajomb.engine.OverscanBorder;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PixelScaler;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.Renderable3DTiles;
import org.catajomb.engine.Renderable3DWalls;
import org.catajomb.engine.RenderableAutoMapIso;
import org.catajomb.engine.RenderableAutoMapTopDown;
import org.catajomb.engine.RenderableSprites;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.engine.TextureAtlas;
import org.catajomb.engine.ViewPorts;
import org.catajomb.system.vulkan.Matrix4f;
import org.catajomb.system.vulkan.VulkanPathTracing;
import org.catajomb.system.vulkan.VulkanRayTracing;
import org.catajomb.system.vulkan.VulkanShaderLoader;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFWVulkan;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.EXTDebugUtils;
import org.lwjgl.vulkan.KHRAccelerationStructure;
import org.lwjgl.vulkan.KHRDeferredHostOperations;
import org.lwjgl.vulkan.KHRRayQuery;
import org.lwjgl.vulkan.KHRSurface;
import org.lwjgl.vulkan.KHRSwapchain;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VK11;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkPhysicalDeviceAccelerationStructureFeaturesKHR;
import org.lwjgl.vulkan.VkPhysicalDeviceFeatures2;
import org.lwjgl.vulkan.VkPhysicalDeviceRayQueryFeaturesKHR;
import org.lwjgl.vulkan.VkPhysicalDeviceVulkan12Features;
import org.lwjgl.vulkan.VkApplicationInfo;
import org.lwjgl.vulkan.VkAttachmentDescription;
import org.lwjgl.vulkan.VkAttachmentReference;
import org.lwjgl.vulkan.VkBufferCopy;
import org.lwjgl.vulkan.VkBufferCreateInfo;
import org.lwjgl.vulkan.VkBufferImageCopy;
import org.lwjgl.vulkan.VkClearValue;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkCommandBufferAllocateInfo;
import org.lwjgl.vulkan.VkCommandBufferBeginInfo;
import org.lwjgl.vulkan.VkCommandPoolCreateInfo;
import org.lwjgl.vulkan.VkDescriptorImageInfo;
import org.lwjgl.vulkan.VkDescriptorPoolCreateInfo;
import org.lwjgl.vulkan.VkDescriptorPoolSize;
import org.lwjgl.vulkan.VkDescriptorSetAllocateInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkDeviceCreateInfo;
import org.lwjgl.vulkan.VkDeviceQueueCreateInfo;
import org.lwjgl.vulkan.VkExtent2D;
import org.lwjgl.vulkan.VkFenceCreateInfo;
import org.lwjgl.vulkan.VkFramebufferCreateInfo;
import org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo;
import org.lwjgl.vulkan.VkImageBlit;
import org.lwjgl.vulkan.VkImageCopy;
import org.lwjgl.vulkan.VkImageCreateInfo;
import org.lwjgl.vulkan.VkImageMemoryBarrier;
import org.lwjgl.vulkan.VkImageViewCreateInfo;
import org.lwjgl.vulkan.VkInstance;
import org.lwjgl.vulkan.VkInstanceCreateInfo;
import org.lwjgl.vulkan.VkMemoryAllocateInfo;
import org.lwjgl.vulkan.VkMemoryRequirements;
import org.lwjgl.vulkan.VkPhysicalDevice;
import org.lwjgl.vulkan.VkPhysicalDeviceMemoryProperties;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties;
import org.lwjgl.vulkan.VkPipelineColorBlendAttachmentState;
import org.lwjgl.vulkan.VkPipelineColorBlendStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineDepthStencilStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineDynamicStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineInputAssemblyStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineLayoutCreateInfo;
import org.lwjgl.vulkan.VkPipelineMultisampleStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineRasterizationStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo;
import org.lwjgl.vulkan.VkPipelineVertexInputStateCreateInfo;
import org.lwjgl.vulkan.VkPipelineViewportStateCreateInfo;
import org.lwjgl.vulkan.VkPresentInfoKHR;
import org.lwjgl.vulkan.VkPushConstantRange;
import org.lwjgl.vulkan.VkQueue;
import org.lwjgl.vulkan.VkQueueFamilyProperties;
import org.lwjgl.vulkan.VkRect2D;
import org.lwjgl.vulkan.VkRenderPassBeginInfo;
import org.lwjgl.vulkan.VkRenderPassCreateInfo;
import org.lwjgl.vulkan.VkSamplerCreateInfo;
import org.lwjgl.vulkan.VkSemaphoreCreateInfo;
import org.lwjgl.vulkan.VkSubmitInfo;
import org.lwjgl.vulkan.VkSubpassDependency;
import org.lwjgl.vulkan.VkSubpassDescription;
import org.lwjgl.vulkan.VkSurfaceCapabilitiesKHR;
import org.lwjgl.vulkan.VkSurfaceFormatKHR;
import org.lwjgl.vulkan.VkSwapchainCreateInfoKHR;
import org.lwjgl.vulkan.VkVertexInputAttributeDescription;
import org.lwjgl.vulkan.VkVertexInputBindingDescription;
import org.lwjgl.vulkan.VkViewport;
import org.lwjgl.vulkan.VkWriteDescriptorSet;

/**
 * Vulkan 1.1 implementation of {@link IRenderer} using LWJGL 3.
 */
public class RendererVulkan implements IRenderer {
    private static final float FLOOR_Z = 2.0f;
    private static final float PLAYER_Z = 1.5f;
    private static final float CEILING_Z = 1.0f;

    private static final int MAX_FRAMES_IN_FLIGHT = 2;
    private static final int VERTEX_FLOATS = 9; // pos3 + uv2 + rgba4
    private static final int VERTEX_STRIDE = VERTEX_FLOATS * Float.BYTES; // 36 bytes
    private static final int VERTEX_BUFFER_BYTES = 8 * 1024 * 1024; // 8 MB per frame
    private static final int MAX_VERTICES_PER_FRAME = VERTEX_BUFFER_BYTES / VERTEX_STRIDE;
    private static final int CAPTURE_WIDTH = 320;
    private static final int CAPTURE_HEIGHT = 200;
    private static final String PORTABILITY_ENUM_EXT = "VK_KHR_portability_enumeration";
    private static final int VK_INSTANCE_CREATE_ENUMERATE_PORTABILITY_BIT_KHR = 0x00000001;

    private record CachedTexture(int width, int height, byte[] pixelData) {
    }

    private static final class VulkanTexture {
        long image;
        long memory;
        long imageView;
        int width;
        int height;
        long descriptorSetNearest;
        long descriptorSetLinear;
    }

    private static final class OffscreenTarget {
        int width;
        int height;
        long colorImage;
        long colorMemory;
        long colorView;
        long depthImage;
        long depthMemory;
        long depthView;
        long framebuffer;
        long descriptorSetNearest;
        long descriptorSetLinear;
    }

    private long windowHandle = MemoryUtil.NULL;
    private int windowWidth = 800;
    private int windowHeight = 600;
    private TextureFilterSetting textureFilter = TextureFilterSetting.NEAREST;
    private TextureUpscaleSetting currentTextureUpscale = TextureUpscaleSetting.OFF;
    private boolean currentVSync = true;
    private boolean pendingVSync = true;
    private boolean framebufferResized = false;
    private int maxTextureSize = 4096;

    private String graphicsApiVersion = "";
    private String graphicsAdapterVendor = "";
    private String graphicsAdapterModel = "";

    private VkInstance instance;
    private long surface = VK10.VK_NULL_HANDLE;
    private VkPhysicalDevice physicalDevice;
    private VkDevice device;
    private int graphicsQueueFamily = -1;
    private int presentQueueFamily = -1;
    private VkQueue graphicsQueue;
    private VkQueue presentQueue;
    private int depthFormat = VK10.VK_FORMAT_D32_SFLOAT;

    private long commandPool = VK10.VK_NULL_HANDLE;
    private long descriptorSetLayout = VK10.VK_NULL_HANDLE;
    private long descriptorPool = VK10.VK_NULL_HANDLE;
    private long pipelineLayout = VK10.VK_NULL_HANDLE;
    private long samplerNearest = VK10.VK_NULL_HANDLE;
    private long samplerLinear = VK10.VK_NULL_HANDLE;
    private long vertShaderModule = VK10.VK_NULL_HANDLE;
    private long fragShaderModule = VK10.VK_NULL_HANDLE;

    private long swapchain = VK10.VK_NULL_HANDLE;
    private int swapchainImageFormat = VK10.VK_FORMAT_B8G8R8A8_UNORM;
    private int swapchainWidth = 800;
    private int swapchainHeight = 600;
    private boolean swapchainSupportsTransferSrc = false;
    private long[] swapchainImages = new long[0];
    private long[] swapchainImageViews = new long[0];
    private long[] swapchainFramebuffers = new long[0];
    private long[] renderFinishedSemaphores = new long[0];
    private long depthImage = VK10.VK_NULL_HANDLE;
    private long depthMemory = VK10.VK_NULL_HANDLE;
    private long depthImageView = VK10.VK_NULL_HANDLE;

    private long mainRenderPass = VK10.VK_NULL_HANDLE;
    private long pipeline2DBlend = VK10.VK_NULL_HANDLE;
    private long pipeline3DWallCull = VK10.VK_NULL_HANDLE;
    private long pipeline3DTileNoWrite = VK10.VK_NULL_HANDLE;
    private long pipeline3DSpriteBlend = VK10.VK_NULL_HANDLE;
    private long pipeline3DSolidNoCull = VK10.VK_NULL_HANDLE;
    private long pipeline3DAdditive = VK10.VK_NULL_HANDLE;
    private long pipeline2DAdditive = VK10.VK_NULL_HANDLE;

    private long offscreenRenderPass = VK10.VK_NULL_HANDLE;
    private long offscreenWallCull = VK10.VK_NULL_HANDLE;
    private long offscreenTileNoWrite = VK10.VK_NULL_HANDLE;
    private long offscreenSpriteBlend = VK10.VK_NULL_HANDLE;
    private long offscreen3DAdditive = VK10.VK_NULL_HANDLE;
    private long offscreen2DAdditive = VK10.VK_NULL_HANDLE;
    private OffscreenTarget offscreenTarget;

    // Hardware ray tracing (VK_KHR_ray_query + VK_KHR_acceleration_structure)
    private boolean rayTracingSupported = false;
    private long rtVertShaderModule = VK10.VK_NULL_HANDLE;
    private long rtFragShaderModule = VK10.VK_NULL_HANDLE;
    private VulkanRayTracing vulkanRayTracing;
    private VulkanPathTracing vulkanPathTracing;
    private int ptFrameCounter = 0;
    private boolean ptRenderedThisFrame = false;
    private long rtPipeline3DWallCull = VK10.VK_NULL_HANDLE;
    private long rtPipeline3DTileNoWrite = VK10.VK_NULL_HANDLE;
    private long rtPipeline3DSpriteBlend = VK10.VK_NULL_HANDLE;
    private long rtOffscreenWallCull = VK10.VK_NULL_HANDLE;
    private long rtOffscreenTileNoWrite = VK10.VK_NULL_HANDLE;
    private long rtOffscreenSpriteBlend = VK10.VK_NULL_HANDLE;

    private VkCommandBuffer[] commandBuffers = new VkCommandBuffer[MAX_FRAMES_IN_FLIGHT];
    private long[] imageAvailableSemaphores = new long[MAX_FRAMES_IN_FLIGHT];
    private long[] inFlightFences = new long[MAX_FRAMES_IN_FLIGHT];
    private long[] vertexBuffers = new long[MAX_FRAMES_IN_FLIGHT];
    private long[] vertexBufferMemories = new long[MAX_FRAMES_IN_FLIGHT];
    private ByteBuffer[] vertexBufferMapped = new ByteBuffer[MAX_FRAMES_IN_FLIGHT];

    private int currentFrame = 0;
    private int currentImageIndex = 0;
    private int lastPresentedImageIndex = -1;
    private boolean frameActive = false;
    private boolean mainRenderPassActive = false;
    private int frameVertexCursor = 0;

    // Active batch state
    private long batchPipeline = VK10.VK_NULL_HANDLE;
    private long batchPipelineLayout = VK10.VK_NULL_HANDLE;
    private long batchDescriptorSet = VK10.VK_NULL_HANDLE;
    private long batchRtDescriptorSet = VK10.VK_NULL_HANDLE;
    private final float[] batchMvp = Matrix4f.identity();
    private int batchVpX = 0;
    private int batchVpY = 0;
    private int batchVpW = 1;
    private int batchVpH = 1;
    private int batchFirstVertex = 0;
    private int batchVertexCount = 0;

    // Bound pipeline state within current render pass
    private long boundPipeline = VK10.VK_NULL_HANDLE;
    private long boundDescriptorSet = VK10.VK_NULL_HANDLE;
    private long boundRtDescriptorSet = VK10.VK_NULL_HANDLE;
    private int boundVpX = -1;
    private int boundVpY = -1;
    private int boundVpW = -1;
    private int boundVpH = -1;
    private float[] boundMvp = null;

    // 2D rendering state
    private float[] base2DMvp = Matrix4f.identity();
    private final Deque<float[]> transform2DStack = new ArrayDeque<>();
    private int active2DVpX = 0;
    private int active2DVpY = 0;
    private int active2DVpW = 1;
    private int active2DVpH = 1;

    // Textures
    private int nextTextureId = 1;
    private final Map<Integer, VulkanTexture> textures = new LinkedHashMap<>();
    private final Map<Integer, CachedTexture> cachedTextures = new LinkedHashMap<>();
    private final Map<Integer, float[]> textureAvgColors = new LinkedHashMap<>();
    private final int[] singleColorTexture = new int[EgaColor.EGA_RANGE];
    private int explosionGlowTexture = 0;
    private int explosionRingTexture = 0;
    private int lensFlareGhostTexture = 0;

    // Screen capture fizzle fade
    private byte[] screenCapturePixels = new byte[CAPTURE_WIDTH * CAPTURE_HEIGHT * 4];
    private boolean screenCaptureDirty = false;
    private int screenCaptureTextureId = 0;

    private boolean initialized = false;
    private boolean destroyed = false;

    public void attachWindow(long windowHandle) {
        this.windowHandle = windowHandle;
    }

    @Override
    public void setup() {
        if (windowHandle == MemoryUtil.NULL) {
            throw new IllegalStateException("RendererVulkan requires attachWindow(windowHandle) before setup()");
        }
        createInstance();
        createSurface();
        pickPhysicalDevice();
        createLogicalDevice();
        createCommandPool();
        createSamplers();
        createDescriptorLayoutAndPool();
        loadShaders();
        if (rayTracingSupported) {
            vulkanRayTracing = new VulkanRayTracing();
            vulkanRayTracing.init(physicalDevice, device, descriptorSetLayout, MAX_FRAMES_IN_FLIGHT);
            vulkanPathTracing = new VulkanPathTracing();
            vulkanPathTracing.init(
                    physicalDevice, device, graphicsQueue, commandPool,
                    depthFormat, samplerNearest, samplerLinear,
                    rtVertShaderModule, vulkanRayTracing.getPipelineLayout(),
                    vulkanRayTracing.getDescriptorSetLayout());
        }
        createSwapchainObjects();
        createOffscreenRenderPassAndPipelines();
        createFrameResources();

        for (int i = 0; i < EgaColor.EGA_RANGE; i++) {
            singleColorTexture[i] = generateSingleColorTexture(i);
        }
        int fxSize = ExplosionTextureGenerator.DEFAULT_TEXTURE_SIZE;
        explosionGlowTexture = generateTextureId();
        uploadRawRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createGlowStarburstTexture(fxSize), explosionGlowTexture);
        explosionRingTexture = generateTextureId();
        uploadRawRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createShockwaveRingTexture(fxSize), explosionRingTexture);
        lensFlareGhostTexture = generateTextureId();
        uploadRawRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createLensFlareGhostTexture(fxSize), lensFlareGhostTexture);

        initialized = true;
    }

    @Override
    public void setWindowDimensions(int windowWidth, int windowHeight) {
        if (this.windowWidth != windowWidth || this.windowHeight != windowHeight) {
            this.windowWidth = windowWidth;
            this.windowHeight = windowHeight;
            this.framebufferResized = true;
        }
    }

    @Override
    public int getWindowWidth() {
        return Math.max(1, windowWidth);
    }

    @Override
    public int getWindowHeight() {
        return Math.max(1, windowHeight);
    }

    @Override
    public void setFrameSettings(FrameSettings frameSettings) {
        this.textureFilter = (frameSettings.textureFilter() == TextureFilterSetting.NEAREST)
                ? TextureFilterSetting.NEAREST : TextureFilterSetting.LINEAR;
        this.pendingVSync = frameSettings.vSyncEnabled();

        TextureUpscaleSetting requestedUpscale = (frameSettings.textureUpscale() != null)
                ? frameSettings.textureUpscale() : TextureUpscaleSetting.OFF;
        if (initialized && requestedUpscale != currentTextureUpscale) {
            currentTextureUpscale = requestedUpscale;
            VK10.vkDeviceWaitIdle(device);
            for (Map.Entry<Integer, CachedTexture> entry : cachedTextures.entrySet()) {
                CachedTexture cached = entry.getValue();
                uploadTextureWithUpscale(
                        cached.width(), cached.height(), cached.pixelData(), entry.getKey(), currentTextureUpscale);
            }
        } else {
            currentTextureUpscale = requestedUpscale;
        }
    }

    @Override
    public void beginFrame() {
        if (!initialized || destroyed) {
            frameActive = false;
            return;
        }
        if (windowWidth <= 0 || windowHeight <= 0) {
            frameActive = false;
            return;
        }

        try (MemoryStack stack = MemoryStack.stackPush()) {
            LongBuffer fenceBuf = stack.longs(inFlightFences[currentFrame]);
            VK10.vkWaitForFences(device, fenceBuf, true, Long.MAX_VALUE);

            if (framebufferResized || pendingVSync != currentVSync) {
                currentVSync = pendingVSync;
                recreateSwapchain();
                framebufferResized = false;
                if (windowWidth <= 0 || windowHeight <= 0) {
                    frameActive = false;
                    return;
                }
            }

            IntBuffer pImageIndex = stack.mallocInt(1);
            int acquireResult = KHRSwapchain.vkAcquireNextImageKHR(
                    device, swapchain, Long.MAX_VALUE,
                    imageAvailableSemaphores[currentFrame], VK10.VK_NULL_HANDLE, pImageIndex);
            if (acquireResult == KHRSwapchain.VK_ERROR_OUT_OF_DATE_KHR) {
                recreateSwapchain();
                frameActive = false;
                return;
            }
            if (acquireResult != VK10.VK_SUCCESS && acquireResult != KHRSwapchain.VK_SUBOPTIMAL_KHR) {
                throw new IllegalStateException("vkAcquireNextImageKHR failed: " + acquireResult);
            }
            currentImageIndex = pImageIndex.get(0);

            VK10.vkResetFences(device, fenceBuf);
            VkCommandBuffer cmd = commandBuffers[currentFrame];
            VK10.vkResetCommandBuffer(cmd, 0);
            VkCommandBufferBeginInfo beginInfo = VkCommandBufferBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_BEGIN_INFO)
                    .flags(VK10.VK_COMMAND_BUFFER_USAGE_ONE_TIME_SUBMIT_BIT);
            checkVk(VK10.vkBeginCommandBuffer(cmd, beginInfo), "vkBeginCommandBuffer");

            frameVertexCursor = 0;
            batchVertexCount = 0;
            batchPipeline = VK10.VK_NULL_HANDLE;
            batchDescriptorSet = VK10.VK_NULL_HANDLE;
            resetBoundState();
            mainRenderPassActive = false;
            ptRenderedThisFrame = false;
            frameActive = true;
        }
    }

    @Override
    public void endFrame() {
        if (!initialized || destroyed || !frameActive) {
            return;
        }

        try (MemoryStack stack = MemoryStack.stackPush()) {
            ensureMainRenderPassActive();
            flushBatch();
            VkCommandBuffer cmd = commandBuffers[currentFrame];
            VK10.vkCmdEndRenderPass(cmd);
            mainRenderPassActive = false;
            checkVk(VK10.vkEndCommandBuffer(cmd), "vkEndCommandBuffer");

            VkSubmitInfo submitInfo = VkSubmitInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SUBMIT_INFO)
                    .waitSemaphoreCount(1)
                    .pWaitSemaphores(stack.longs(imageAvailableSemaphores[currentFrame]))
                    .pWaitDstStageMask(stack.ints(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT))
                    .pCommandBuffers(stack.pointers(cmd))
                    .pSignalSemaphores(stack.longs(renderFinishedSemaphores[currentImageIndex]));
            checkVk(VK10.vkQueueSubmit(graphicsQueue, submitInfo, inFlightFences[currentFrame]), "vkQueueSubmit");

            VkPresentInfoKHR presentInfo = VkPresentInfoKHR.calloc(stack)
                    .sType(KHRSwapchain.VK_STRUCTURE_TYPE_PRESENT_INFO_KHR)
                    .pWaitSemaphores(stack.longs(renderFinishedSemaphores[currentImageIndex]))
                    .swapchainCount(1)
                    .pSwapchains(stack.longs(swapchain))
                    .pImageIndices(stack.ints(currentImageIndex));
            int presentResult = KHRSwapchain.vkQueuePresentKHR(presentQueue, presentInfo);
            lastPresentedImageIndex = currentImageIndex;
            if (presentResult == KHRSwapchain.VK_ERROR_OUT_OF_DATE_KHR
                    || presentResult == KHRSwapchain.VK_SUBOPTIMAL_KHR) {
                framebufferResized = true;
            } else if (presentResult != VK10.VK_SUCCESS) {
                throw new IllegalStateException("vkQueuePresentKHR failed: " + presentResult);
            }

            currentFrame = (currentFrame + 1) % MAX_FRAMES_IN_FLIGHT;
            if (!ptRenderedThisFrame && vulkanPathTracing != null) {
                vulkanPathTracing.invalidateHistory();
            }
            frameActive = false;
        }
    }

    @Override
    public void destroy() {
        if (destroyed) {
            return;
        }
        destroyed = true;
        initialized = false;
        if (device != null) {
            VK10.vkDeviceWaitIdle(device);
        }

        destroyOffscreenTarget();
        destroyOffscreenPipelines();
        if (vulkanPathTracing != null) {
            vulkanPathTracing.destroy();
            vulkanPathTracing = null;
        }
        if (vulkanRayTracing != null) {
            vulkanRayTracing.destroy();
            vulkanRayTracing = null;
        }

        for (VulkanTexture tex : textures.values()) {
            destroyVulkanTexture(tex);
        }
        textures.clear();
        cachedTextures.clear();
        textureAvgColors.clear();

        if (device != null) {
            for (int i = 0; i < MAX_FRAMES_IN_FLIGHT; i++) {
                if (vertexBuffers[i] != VK10.VK_NULL_HANDLE) {
                    VK10.vkUnmapMemory(device, vertexBufferMemories[i]);
                    VK10.vkDestroyBuffer(device, vertexBuffers[i], null);
                    VK10.vkFreeMemory(device, vertexBufferMemories[i], null);
                    vertexBuffers[i] = VK10.VK_NULL_HANDLE;
                }
                if (imageAvailableSemaphores[i] != VK10.VK_NULL_HANDLE) {
                    VK10.vkDestroySemaphore(device, imageAvailableSemaphores[i], null);
                }
                if (inFlightFences[i] != VK10.VK_NULL_HANDLE) {
                    VK10.vkDestroyFence(device, inFlightFences[i], null);
                }
            }
        }

        destroySwapchainObjects();

        if (device != null) {
            if (vertShaderModule != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyShaderModule(device, vertShaderModule, null);
            }
            if (fragShaderModule != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyShaderModule(device, fragShaderModule, null);
            }
            if (rtVertShaderModule != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyShaderModule(device, rtVertShaderModule, null);
            }
            if (rtFragShaderModule != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyShaderModule(device, rtFragShaderModule, null);
            }
            if (samplerNearest != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroySampler(device, samplerNearest, null);
            }
            if (samplerLinear != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroySampler(device, samplerLinear, null);
            }
            if (pipelineLayout != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyPipelineLayout(device, pipelineLayout, null);
            }
            if (descriptorPool != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyDescriptorPool(device, descriptorPool, null);
            }
            if (descriptorSetLayout != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyDescriptorSetLayout(device, descriptorSetLayout, null);
            }
            if (commandPool != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyCommandPool(device, commandPool, null);
            }
            VK10.vkDestroyDevice(device, null);
            device = null;
        }
        if (instance != null) {
            if (surface != VK10.VK_NULL_HANDLE) {
                KHRSurface.vkDestroySurfaceKHR(instance, surface, null);
                surface = VK10.VK_NULL_HANDLE;
            }
            VK10.vkDestroyInstance(instance, null);
            instance = null;
        }
    }

    @Override
    public int generateTextureId() {
        return nextTextureId++;
    }

    @Override
    public void loadPixelDataIntoTexture(int width, int height, byte[] pixelData, int textureId) {
        if (!initialized || destroyed) {
            return;
        }
        cachedTextures.put(textureId, new CachedTexture(width, height, pixelData.clone()));
        uploadTextureWithUpscale(width, height, pixelData, textureId, currentTextureUpscale);
    }

    private void uploadTextureWithUpscale(
            int width, int height, byte[] pixelData, int textureId, TextureUpscaleSetting upscale) {
        int factor = upscale.getScaleFactor();
        while (factor > 1 && ((long) width * factor > maxTextureSize || (long) height * factor > maxTextureSize)) {
            factor /= 2;
        }
        byte[] uploadData = (factor == 1) ? pixelData : PixelScaler.upscale(pixelData, width, height, factor);
        uploadRawRgbaTexture(width * factor, height * factor, uploadData, textureId);
    }

    private int generateSingleColorTexture(int colorIndex) {
        int width = 8;
        int height = 8;
        byte[] data = new byte[width * height * 4];
        EgaColor.RgbColor c = EgaColor.egaToRgb(colorIndex);
        for (int i = 0, o = 0; i < width * height; i++, o += 4) {
            data[o] = (byte) c.red();
            data[o + 1] = (byte) c.green();
            data[o + 2] = (byte) c.blue();
            data[o + 3] = (byte) 255;
        }
        int id = generateTextureId();
        uploadRawRgbaTexture(width, height, data, id);
        return id;
    }

    private void uploadRawRgbaTexture(int width, int height, byte[] pixelData, int textureId) {
        VulkanTexture existing = textures.get(textureId);
        if (existing != null && frameActive) {
            flushBatch();
            VK10.vkQueueWaitIdle(graphicsQueue);
        }
        if (existing != null) {
            destroyVulkanTexture(existing);
            textures.remove(textureId);
        }

        long imageSize = (long) width * height * 4L;
        long[] stagingBuf = new long[1];
        long[] stagingMem = new long[1];
        createBuffer(imageSize,
                VK10.VK_BUFFER_USAGE_TRANSFER_SRC_BIT,
                VK10.VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT | VK10.VK_MEMORY_PROPERTY_HOST_COHERENT_BIT,
                stagingBuf, stagingMem);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            PointerBuffer ppData = stack.mallocPointer(1);
            checkVk(VK10.vkMapMemory(device, stagingMem[0], 0, imageSize, 0, ppData), "vkMapMemory");
            ByteBuffer dst = ppData.getByteBuffer(0, (int) imageSize);
            dst.put(pixelData, 0, (int) imageSize);
            VK10.vkUnmapMemory(device, stagingMem[0]);
        }

        long[] image = new long[1];
        long[] memory = new long[1];
        createImage(width, height,
                VK10.VK_FORMAT_R8G8B8A8_UNORM,
                VK10.VK_IMAGE_TILING_OPTIMAL,
                VK10.VK_IMAGE_USAGE_TRANSFER_DST_BIT | VK10.VK_IMAGE_USAGE_SAMPLED_BIT,
                VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT,
                image, memory);

        VkCommandBuffer cmd = beginSingleTimeCommands();
        transitionImageLayout(cmd, image[0],
                VK10.VK_IMAGE_LAYOUT_UNDEFINED,
                VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        copyBufferToImage(cmd, stagingBuf[0], image[0], width, height);
        transitionImageLayout(cmd, image[0],
                VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL,
                VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        endSingleTimeCommands(cmd);

        VK10.vkDestroyBuffer(device, stagingBuf[0], null);
        VK10.vkFreeMemory(device, stagingMem[0], null);

        VulkanTexture tex = new VulkanTexture();
        tex.image = image[0];
        tex.memory = memory[0];
        tex.imageView = createImageView(tex.image, VK10.VK_FORMAT_R8G8B8A8_UNORM, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        tex.width = width;
        tex.height = height;
        tex.descriptorSetNearest = allocateAndUpdateDescriptorSet(tex.imageView, samplerNearest);
        tex.descriptorSetLinear = allocateAndUpdateDescriptorSet(tex.imageView, samplerLinear);
        textures.put(textureId, tex);
        textureAvgColors.put(textureId, VulkanRayTracing.computeAverageOpaqueRgb(pixelData, width, height));
    }

    private void destroyVulkanTexture(VulkanTexture tex) {
        if (device == null || tex == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            if (tex.descriptorSetNearest != VK10.VK_NULL_HANDLE) {
                VK10.vkFreeDescriptorSets(device, descriptorPool, stack.longs(tex.descriptorSetNearest));
            }
            if (tex.descriptorSetLinear != VK10.VK_NULL_HANDLE) {
                VK10.vkFreeDescriptorSets(device, descriptorPool, stack.longs(tex.descriptorSetLinear));
            }
        }
        if (tex.imageView != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImageView(device, tex.imageView, null);
        }
        if (tex.image != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImage(device, tex.image, null);
        }
        if (tex.memory != VK10.VK_NULL_HANDLE) {
            VK10.vkFreeMemory(device, tex.memory, null);
        }
    }

    private long getDescriptorSetForTexture(int textureId) {
        VulkanTexture tex = textures.get(textureId);
        if (tex == null) {
            tex = textures.get(singleColorTexture[0]);
        }
        if (tex == null) {
            return VK10.VK_NULL_HANDLE;
        }
        return (textureFilter == TextureFilterSetting.NEAREST) ? tex.descriptorSetNearest : tex.descriptorSetLinear;
    }

    private long getLinearDescriptorSetForTexture(int textureId) {
        VulkanTexture tex = textures.get(textureId);
        if (tex == null) {
            tex = textures.get(singleColorTexture[0]);
        }
        return (tex != null) ? tex.descriptorSetLinear : VK10.VK_NULL_HANDLE;
    }

    // -------------------------------------------------------------------------
    // 2D Rendering
    // -------------------------------------------------------------------------

    @Override
    public void prepare2DRendering(boolean helpWindow) {
        if (!frameActive) {
            return;
        }
        ensureMainRenderPassActive();
        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(swapchainWidth, swapchainHeight, helpWindow);
        base2DMvp = Matrix4f.ortho2DVulkan(rect.left(), rect.right(), rect.bottom(), rect.top());
        transform2DStack.clear();
        active2DVpX = 0;
        active2DVpY = 0;
        active2DVpW = swapchainWidth;
        active2DVpH = swapchainHeight;
    }

    @Override
    public void unprepare2DRendering() {
        flushBatch();
    }

    @Override
    public void push2DTransform(float anchorX, float anchorY, float scale) {
        float[] t = Matrix4f.multiply(
                Matrix4f.translate(anchorX, anchorY, 0.0f),
                Matrix4f.multiply(
                        Matrix4f.scale(scale, scale, 1.0f),
                        Matrix4f.translate(-anchorX, -anchorY, 0.0f)));
        float[] parent = active2DMvp();
        transform2DStack.push(Matrix4f.multiply(parent, t));
    }

    @Override
    public void pop2DTransform() {
        if (!transform2DStack.isEmpty()) {
            transform2DStack.pop();
        }
    }

    private float[] active2DMvp() {
        return transform2DStack.isEmpty() ? base2DMvp : transform2DStack.peek();
    }

    @Override
    public void render2DPicture(Picture picture, int offsetX, int offsetY) {
        if (picture == null || !frameActive) {
            return;
        }
        ensureMainRenderPassActive();
        int width = picture.getImageWidth();
        int height = picture.getImageHeight();
        float relW = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
        float relH = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(picture.getTextureId()),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
        emitQuad(
                offsetX, offsetY + height, 0.0f, 0.0f, relH,
                offsetX + width, offsetY + height, 0.0f, relW, relH,
                offsetX + width, offsetY, 0.0f, relW, 0.0f,
                offsetX, offsetY, 0.0f, 0.0f, 0.0f,
                1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public void render2DPictureSegment(
            Picture picture,
            int offsetX,
            int offsetY,
            int segmentOffsetX,
            int segmentOffsetY,
            int segmentWidth,
            int segmentHeight) {
        if (picture == null || !frameActive) {
            return;
        }
        ensureMainRenderPassActive();
        float tw = (float) picture.getTextureWidth();
        float th = (float) picture.getTextureHeight();
        float u0 = segmentOffsetX / tw;
        float u1 = (segmentOffsetX + segmentWidth) / tw;
        float v0 = segmentOffsetY / th;
        float v1 = (segmentOffsetY + segmentHeight) / th;

        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(picture.getTextureId()),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
        emitQuad(
                offsetX, offsetY + segmentHeight, 0.0f, u0, v1,
                offsetX + segmentWidth, offsetY + segmentHeight, 0.0f, u1, v1,
                offsetX + segmentWidth, offsetY, 0.0f, u1, v0,
                offsetX, offsetY, 0.0f, u0, v0,
                1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public void render2DBar(int x, int y, int width, int height, int colorIndex) {
        if (!frameActive) {
            return;
        }
        ensureMainRenderPassActive();
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(singleColorTexture[colorIndex]),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
        emitQuad(
                x, y + height, 0.0f, 0.0f, 1.0f,
                x + width, y + height, 0.0f, 1.0f, 1.0f,
                x + width, y, 0.0f, 1.0f, 0.0f,
                x, y, 0.0f, 0.0f, 0.0f,
                1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public void renderTiles(RenderableTiles renderableTiles) {
        if (!frameActive) {
            return;
        }
        TextureAtlas textureAtlas = renderableTiles.getTextureAtlas();
        List<RenderableTiles.RenderableTile> tiles = renderableTiles.getTiles();
        if (tiles.isEmpty()) {
            return;
        }
        ensureMainRenderPassActive();
        int imageWidth = textureAtlas.getImageWidth();
        int imageHeight = textureAtlas.getImageWidth();
        float imageRelWidth = textureAtlas.getImageRelativeWidth();
        float imageRelHeight = textureAtlas.getImageRelativeHeight();

        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(textureAtlas.getTextureId()),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
        for (RenderableTiles.RenderableTile tile : tiles) {
            int ox = tile.offsetX();
            int oy = tile.offsetY();
            float u0 = textureAtlas.getImageRelativeOffsetX(tile.imageIndex());
            float v0 = textureAtlas.getImageRelativeOffsetY(tile.imageIndex());
            emitQuad(
                    ox + imageWidth, oy + imageHeight, 0.0f, u0 + imageRelWidth, v0 + imageRelHeight,
                    ox, oy + imageHeight, 0.0f, u0, v0 + imageRelHeight,
                    ox, oy, 0.0f, u0, v0,
                    ox + imageWidth, oy, 0.0f, u0 + imageRelWidth, v0,
                    1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    @Override
    public void renderText(RenderableText renderableText) {
        if (!frameActive) {
            return;
        }
        List<RenderableText.RenderableCharacter> characters = renderableText.getText();
        if (characters.isEmpty()) {
            return;
        }
        ensureMainRenderPassActive();
        Font font = renderableText.getFont();
        TextureAtlas textureAtlas = font.getTextureAtlas();
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(textureAtlas.getTextureId()),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);

        for (RenderableText.RenderableCharacter ch : characters) {
            EgaColor.RgbColor c = EgaColor.egaToRgb(ch.color());
            float r = c.red() / 256.0f;
            float g = c.green() / 256.0f;
            float b = c.blue() / 256.0f;

            int charIndex = ch.imageIndex() & 0xFF;
            int ox = ch.offsetX();
            int oy = ch.offsetY();
            int charWidth = font.getCharacterWidth(charIndex);
            int charHeight = textureAtlas.getImageHeight();
            float th = textureAtlas.getImageRelativeHeight();
            float tw = textureAtlas.getImageRelativeWidth()
                    * ((float) charWidth / (float) textureAtlas.getImageWidth());
            float u0 = textureAtlas.getImageRelativeOffsetX(charIndex);
            float v0 = textureAtlas.getImageRelativeOffsetY(charIndex);

            emitQuad(
                    ox, oy + charHeight, 0.0f, u0, v0 + th,
                    ox + charWidth, oy + charHeight, 0.0f, u0 + tw, v0 + th,
                    ox + charWidth, oy, 0.0f, u0 + tw, v0,
                    ox, oy, 0.0f, u0, v0,
                    r, g, b, 1.0f);
        }
    }

    @Override
    public int getAdditionalMarginDueToWideScreen(float aspectRatio) {
        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(swapchainWidth, swapchainHeight, false);
        if (aspectRatio < (4.0f / 3.0f) + 0.0001f) {
            return 0;
        }
        double marginIncludingOverscanBorder = (rect.right() - rect.left() - 320.0) / 2.0;
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double marginExcludingOverscanBorder = marginIncludingOverscanBorder - overscanBorderWidth;
        return (marginExcludingOverscanBorder > 0.0) ? (int) (marginExcludingOverscanBorder + 0.5) : 0;
    }

    // -------------------------------------------------------------------------
    // 3D Rendering
    // -------------------------------------------------------------------------

    @Override
    public void render3DScene(Renderable3DScene scene) {
        if (!frameActive) {
            return;
        }

        boolean usePt = rayTracingSupported && vulkanRayTracing != null && vulkanPathTracing != null
                && scene.getPathTracing() && !mainRenderPassActive;
        boolean useRt = !usePt && rayTracingSupported && vulkanRayTracing != null
                && scene.getRayTracing() && !mainRenderPassActive;
        boolean useDenoisedRt = useRt && vulkanPathTracing != null
                && scene.getRtDenoising() != ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF;
        boolean useMrtPipeline = usePt || useDenoisedRt;
        int denoisingMode = scene.getRtDenoising();
        if (usePt || useRt) {
            if (useMrtPipeline) {
                ptFrameCounter++;
            }
            vulkanRayTracing.recordBuild(
                    commandBuffers[currentFrame], currentFrame, scene, textureAvgColors,
                    useMrtPipeline ? ptFrameCounter : 0);
        }

        if (scene.getOriginalScreenResolution() && !mainRenderPassActive) {
            ViewPorts.ViewPortRect3D rect3D = scene.getActive3DViewArea();
            int additionalMargin = getAdditionalMarginDueToWideScreen(scene.getAspectRatio());
            int bufferWidth = Math.max(1, rect3D.width + (additionalMargin * 2));
            int bufferHeight = Math.max(1, rect3D.height);
            ensureOffscreenTarget(bufferWidth, bufferHeight);

            double aspect = (double) bufferWidth / ((double) bufferHeight * 1.2);
            float[] mvp = buildCameraMvp(scene, aspect);

            if (useMrtPipeline) {
                recordMrtAndDenoisePasses(scene, mvp, bufferWidth, bufferHeight, usePt, denoisingMode);
            }

            try (MemoryStack stack = MemoryStack.stackPush()) {
                VkClearValue.Buffer clearValues = VkClearValue.calloc(2, stack);
                clearValues.get(0).color().float32(stack.floats(0.0f, 0.0f, 0.0f, 1.0f));
                clearValues.get(1).depthStencil().set(1.0f, 0);

                VkRenderPassBeginInfo rpBegin = VkRenderPassBeginInfo.calloc(stack)
                        .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_BEGIN_INFO)
                        .renderPass(offscreenRenderPass)
                        .framebuffer(offscreenTarget.framebuffer)
                        .pClearValues(clearValues);
                rpBegin.renderArea().offset().set(0, 0);
                rpBegin.renderArea().extent().set(bufferWidth, bufferHeight);

                resetBoundState();
                batchPipeline = VK10.VK_NULL_HANDLE;
                batchVertexCount = 0;
                VK10.vkCmdBeginRenderPass(commandBuffers[currentFrame], rpBegin, VK10.VK_SUBPASS_CONTENTS_INLINE);

                if (useMrtPipeline) {
                    vulkanPathTracing.recordDisplayPass(
                            commandBuffers[currentFrame], true,
                            vulkanRayTracing.getDescriptorSet(currentFrame),
                            mvp, 0, 0, bufferWidth, bufferHeight, usePt, denoisingMode);
                    resetBoundState();
                    ptRenderedThisFrame = true;
                } else if (useRt) {
                    render3DGeometryRayTraced(scene, mvp, 0, 0, bufferWidth, bufferHeight,
                            rtOffscreenTileNoWrite, rtOffscreenWallCull, rtOffscreenSpriteBlend);
                } else {
                    render3DGeometry(scene, mvp, 0, 0, bufferWidth, bufferHeight,
                            offscreenTileNoWrite, offscreenWallCull, offscreenSpriteBlend);
                }
                if (scene.getDynamicLighting() && !scene.getExplosionEffects().isEmpty()) {
                    renderExplosionEffects(scene, mvp, aspect, 0, 0, bufferWidth, bufferHeight,
                            offscreen3DAdditive, offscreen2DAdditive);
                }
                flushBatch();
                VK10.vkCmdEndRenderPass(commandBuffers[currentFrame]);
                resetBoundState();
            }

            prepare2DRendering(false);
            long desc = (textureFilter == TextureFilterSetting.NEAREST)
                    ? offscreenTarget.descriptorSetNearest : offscreenTarget.descriptorSetLinear;
            int offsetX = rect3D.left - additionalMargin;
            int offsetY = rect3D.bottom - rect3D.height;
            beginBatch(pipeline2DBlend, desc, active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
            emitQuad(
                    offsetX, offsetY, 0.0f, 0.0f, 0.0f,
                    offsetX + bufferWidth, offsetY, 0.0f, 1.0f, 0.0f,
                    offsetX + bufferWidth, offsetY + bufferHeight, 0.0f, 1.0f, 1.0f,
                    offsetX, offsetY + bufferHeight, 0.0f, 0.0f, 1.0f,
                    1.0f, 1.0f, 1.0f, 1.0f);
            return;
        }

        ViewPorts.ViewPortRect3D glRect = ViewPorts.get3D(
                swapchainWidth, swapchainHeight, scene.getAspectRatio(), scene.getActive3DViewArea());
        Matrix4f.ViewportRect vp = Matrix4f.glViewportToVulkan(
                glRect.left, glRect.bottom, glRect.width, glRect.height, swapchainWidth, swapchainHeight);
        double aspect = (double) glRect.width / (double) Math.max(1, glRect.height);
        float[] mvp = buildCameraMvp(scene, aspect);

        if (useMrtPipeline) {
            recordMrtAndDenoisePasses(scene, mvp, vp.width(), vp.height(), usePt, denoisingMode);
        }

        ensureMainRenderPassActive();

        if (useMrtPipeline) {
            vulkanPathTracing.recordDisplayPass(
                    commandBuffers[currentFrame], false,
                    vulkanRayTracing.getDescriptorSet(currentFrame),
                    mvp, vp.x(), vp.y(), vp.width(), vp.height(), usePt, denoisingMode);
            resetBoundState();
            ptRenderedThisFrame = true;
        } else if (useRt) {
            render3DGeometryRayTraced(scene, mvp, vp.x(), vp.y(), vp.width(), vp.height(),
                    rtPipeline3DTileNoWrite, rtPipeline3DWallCull, rtPipeline3DSpriteBlend);
        } else {
            render3DGeometry(scene, mvp, vp.x(), vp.y(), vp.width(), vp.height(),
                    pipeline3DTileNoWrite, pipeline3DWallCull, pipeline3DSpriteBlend);
        }
        if (scene.getDynamicLighting() && !scene.getExplosionEffects().isEmpty()) {
            renderExplosionEffects(scene, mvp, aspect, vp.x(), vp.y(), vp.width(), vp.height(),
                    pipeline3DAdditive, pipeline2DAdditive);
        }
    }

    private void recordMrtAndDenoisePasses(
            Renderable3DScene scene, float[] mvp, int width, int height, boolean isPathTracing, int denoisingMode) {
        vulkanPathTracing.ensureTargets(width, height);
        resetBoundState();
        batchPipeline = VK10.VK_NULL_HANDLE;
        batchVertexCount = 0;
        vulkanPathTracing.beginTracePass(commandBuffers[currentFrame]);
        long tilePl = isPathTracing ? vulkanPathTracing.getTilePipeline() : vulkanPathTracing.getRtMrtTilePipeline();
        long wallPl = isPathTracing ? vulkanPathTracing.getWallPipeline() : vulkanPathTracing.getRtMrtWallPipeline();
        long spritePl = isPathTracing ? vulkanPathTracing.getSpritePipeline() : vulkanPathTracing.getRtMrtSpritePipeline();
        render3DGeometryRayTraced(scene, mvp, 0, 0, width, height, tilePl, wallPl, spritePl);
        flushBatch();
        VK10.vkCmdEndRenderPass(commandBuffers[currentFrame]);
        resetBoundState();
        vulkanPathTracing.recordTemporalPass(commandBuffers[currentFrame], scene, mvp, isPathTracing, denoisingMode);
        vulkanPathTracing.recordAtrousPasses(commandBuffers[currentFrame], denoisingMode);
        resetBoundState();
    }

    private void renderExplosionEffects(
            Renderable3DScene scene,
            float[] mvp,
            double aspect,
            int vpX, int vpY, int vpW, int vpH,
            long additive3DPipeline,
            long additive2DPipeline) {
        List<ExplosionEffect> effects = scene.getExplosionEffects();
        if (effects.isEmpty() || explosionGlowTexture == 0) {
            return;
        }

        double camRad = Math.toRadians(scene.getAngle());
        float rightX = (float) Math.cos(camRad);
        float rightY = (float) Math.sin(camRad);
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        long glowDesc = getLinearDescriptorSetForTexture(explosionGlowTexture);
        long ringDesc = getLinearDescriptorSetForTexture(explosionRingTexture);
        long ghostDesc = getLinearDescriptorSetForTexture(lensFlareGhostTexture);

        // 1. World-space additive explosion layers
        for (ExplosionEffect e : effects) {
            float p = Math.min(1.0f, Math.max(0.0f, e.progress()));
            float invP = 1.0f - p;
            float intensity = e.intensity();

            float toCamX = camX - e.x();
            float toCamY = camY - e.y();
            float toCamLen = (float) Math.sqrt(toCamX * toCamX + toCamY * toCamY);
            float nudgeX = (toCamLen > 1e-4f) ? (toCamX / toCamLen) * 0.08f : 0.0f;
            float nudgeY = (toCamLen > 1e-4f) ? (toCamY / toCamLen) * 0.08f : 0.0f;
            float ex = e.x() + nudgeX;
            float ey = e.y() + nudgeY;
            float ez = e.z();

            float coreSize = (0.42f + 0.55f * p) * intensity;
            float coreAlpha = (float) Math.pow(invP, 1.25);
            float cr = 1.0f;
            float cg = 0.96f - 0.52f * p;
            float cb = 0.85f * (1.0f - Math.min(1.0f, p * 1.45f));
            beginBatch(additive3DPipeline, glowDesc, mvp, vpX, vpY, vpW, vpH);
            emitBillboardQuad(ex, ey, ez, rightX, rightY, coreSize, coreSize, cr, cg, cb, coreAlpha);

            float ringSize = (0.14f + 0.78f * p) * intensity;
            float ringAlpha = (float) Math.pow(invP, 1.45) * 0.85f;
            beginBatch(additive3DPipeline, ringDesc, mvp, vpX, vpY, vpW, vpH);
            emitBillboardQuad(ex, ey, ez, rightX, rightY, ringSize, ringSize, 1.0f, 0.72f, 0.28f, ringAlpha);

            if (p < 0.75f) {
                float barAlpha = (float) Math.pow(1.0 - (p / 0.75), 1.4) * 0.85f;
                beginBatch(additive3DPipeline, glowDesc, mvp, vpX, vpY, vpW, vpH);
                emitBillboardQuad(ex, ey, ez, rightX, rightY,
                        coreSize * 3.2f, coreSize * 0.28f, 1.0f, 0.90f, 0.65f, barAlpha);
            }

            beginBatch(additive3DPipeline, glowDesc, mvp, vpX, vpY, vpW, vpH);
            int sparkCount = 10;
            for (int s = 0; s < sparkCount; s++) {
                double hash = Math.sin((e.seed() + s * 17) * 12.9898) * 43758.5453;
                double frac = hash - Math.floor(hash);
                double angle = (s * (Math.PI * 2.0 / sparkCount)) + (frac - 0.5) * 0.45;
                float speed = 0.65f + (float) frac * 0.75f;
                float dist = (0.12f + 0.85f * p * speed) * intensity;
                float spX = ex + (float) Math.cos(angle) * dist * rightX;
                float spY = ey + (float) Math.cos(angle) * dist * rightY;
                float spZ = ez - (float) Math.sin(angle) * dist + (0.22f * p * p);
                float spSize = (0.09f - 0.04f * p) * intensity;
                emitBillboardQuad(spX, spY, spZ, rightX, rightY, spSize, spSize,
                        1.0f, 0.82f - 0.35f * p, 0.28f, invP * 0.95f);
            }
        }

        // 2. Screen-space optical lens flares in NDC (Vulkan Y flipped)
        float[] identity = Matrix4f.identity();
        double fovY = scene.getEffectiveFieldOfView();
        for (ExplosionEffect e : effects) {
            List<ExplosionEffect.LensFlareElement> flares = ExplosionEffect.computeLensFlareElements(
                    e, camX, camY, scene.getAngle(), fovY, aspect);
            for (ExplosionEffect.LensFlareElement f : flares) {
                long desc = f.streak() ? glowDesc : ghostDesc;
                float cyVk = -f.ndcYGl();
                float hw = f.halfWidthNdc();
                float hh = f.halfHeightNdc();
                beginBatch(additive2DPipeline, desc, identity, vpX, vpY, vpW, vpH);
                emitQuad(
                        f.ndcX() - hw, cyVk + hh, 0.0f, 0.0f, 1.0f,
                        f.ndcX() + hw, cyVk + hh, 0.0f, 1.0f, 1.0f,
                        f.ndcX() + hw, cyVk - hh, 0.0f, 1.0f, 0.0f,
                        f.ndcX() - hw, cyVk - hh, 0.0f, 0.0f, 0.0f,
                        f.r(), f.g(), f.b(), f.alpha());
            }
        }
    }

    private void emitBillboardQuad(
            float cx, float cy, float cz,
            float rightX, float rightY,
            float halfW, float halfH,
            float r, float g, float b, float a) {
        float xL = cx - rightX * halfW;
        float yL = cy - rightY * halfW;
        float xR = cx + rightX * halfW;
        float yR = cy + rightY * halfW;
        float zBottom = cz + halfH;
        float zTop = cz - halfH;
        emitQuad(
                xL, yL, zBottom, 0.0f, 1.0f,
                xR, yR, zBottom, 1.0f, 1.0f,
                xR, yR, zTop, 1.0f, 0.0f,
                xL, yL, zTop, 0.0f, 0.0f,
                r, g, b, a);
    }

    private void render3DGeometryRayTraced(
            Renderable3DScene scene,
            float[] mvp,
            int vpX, int vpY, int vpW, int vpH,
            long tilePipeline,
            long wallPipeline,
            long spritePipeline) {
        long rtLayout = vulkanRayTracing.getPipelineLayout();
        long rtSet = vulkanRayTracing.getDescriptorSet(currentFrame);

        // Floor and ceiling tiles
        Renderable3DTiles tiles = scene.get3DTiles();
        List<Renderable3DTiles.TileCoordinate> coords = tiles.getTileCoordinates();
        if (!coords.isEmpty()) {
            beginBatch(tilePipeline, rtLayout, getDescriptorSetForTexture(singleColorTexture[tiles.getFloorColor()]),
                    rtSet, mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DTiles.TileCoordinate tile : coords) {
                float tx = tile.x();
                float ty = tile.y();
                emitQuadNormal(
                        tx + 1.0f, ty, FLOOR_Z, 0.0f, 1.0f,
                        tx + 1.0f, ty + 1.0f, FLOOR_Z, 1.0f, 1.0f,
                        tx, ty + 1.0f, FLOOR_Z, 1.0f, 0.0f,
                        tx, ty, FLOOR_Z, 0.0f, 0.0f,
                        0.0f, 0.0f, -1.0f, 1.0f);
            }
            if (!tiles.isOnlyFloor()) {
                float ceilingZ = scene.getCeilingZ();
                beginBatch(tilePipeline, rtLayout, getDescriptorSetForTexture(singleColorTexture[tiles.getCeilingColor()]),
                        rtSet, mvp, vpX, vpY, vpW, vpH);
                for (Renderable3DTiles.TileCoordinate tile : coords) {
                    float tx = tile.x();
                    float ty = tile.y();
                    emitQuadNormal(
                            tx + 1.0f, ty, ceilingZ, 0.0f, 1.0f,
                            tx + 1.0f, ty + 1.0f, ceilingZ, 1.0f, 1.0f,
                            tx, ty + 1.0f, ceilingZ, 1.0f, 0.0f,
                            tx, ty, ceilingZ, 0.0f, 0.0f,
                            0.0f, 0.0f, 1.0f, 1.0f);
                }
            }
        }

        // Walls (stacked 1-unit tiers for repeated textures on double height)
        List<Renderable3DScene.WallVerticalTier> tiers =
                Renderable3DScene.computeWallVerticalTiers(FLOOR_Z, scene.getWallHeight());
        for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry
                : scene.getWalls().getTextureToWallsMap().entrySet()) {
            beginBatch(wallPipeline, rtLayout, getDescriptorSetForTexture(entry.getKey()),
                    rtSet, mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DWalls.WallCoordinate c : entry.getValue()) {
                float dx = c.x2() - c.x1();
                float dy = c.y2() - c.y1();
                float nx = dy;
                float ny = -dx;
                float len = (float) Math.sqrt(nx * nx + ny * ny);
                if (len > 1e-4f) {
                    nx /= len;
                    ny /= len;
                }
                for (Renderable3DScene.WallVerticalTier tier : tiers) {
                    emitQuadNormal(
                            c.x1(), c.y1(), tier.bottomZ(), 1.0f, tier.bottomV(),
                            c.x2(), c.y2(), tier.bottomZ(), 0.0f, tier.bottomV(),
                            c.x2(), c.y2(), tier.topZ(), 0.0f, tier.topV(),
                            c.x1(), c.y1(), tier.topZ(), 1.0f, tier.topV(),
                            nx, ny, 0.0f, 1.0f);
                }
            }
        }

        // Sprites (useNormal = 0.0)
        RenderableSprites renderableSprites = scene.getSprites();
        for (RenderableSprites.RenderableSprite sprite : renderableSprites.getSprites()) {
            Picture picture = sprite.picture;
            if (picture == null) {
                continue;
            }
            float angleDeg = switch (sprite.orientation) {
                case ROTATED_TOWARDS_PLAYER -> renderableSprites.getAngle();
                case ISOMETRIC -> 315.0f;
                case ALONG_Y_AXIS -> 90.0f;
                case ALONG_X_AXIS -> 0.0f;
            };
            double rad = Math.toRadians(angleDeg);
            float cos = (float) Math.cos(rad);
            float sin = (float) Math.sin(rad);
            float halfWidth = (float) picture.getImageWidth() / 128.0f;
            float topZ = CEILING_Z + ((float) picture.getImageHeight() / 64.0f) * (FLOOR_Z - CEILING_Z);
            float zOffset = (sprite.orientation == RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER)
                    ? 0.0625f : 0.0f;

            float xLeft = sprite.offsetX - halfWidth * cos;
            float yLeft = sprite.offsetY - halfWidth * sin;
            float xRight = sprite.offsetX + halfWidth * cos;
            float yRight = sprite.offsetY + halfWidth * sin;
            float zBottom = CEILING_Z + zOffset;
            float zTop = topZ + zOffset;

            float relW = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
            float relH = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

            beginBatch(spritePipeline, rtLayout, getDescriptorSetForTexture(picture.getTextureId()),
                    rtSet, mvp, vpX, vpY, vpW, vpH);
            emitQuadNormal(
                    xLeft, yLeft, zBottom, 0.0f, 0.0f,
                    xRight, yRight, zBottom, relW, 0.0f,
                    xRight, yRight, zTop, relW, relH,
                    xLeft, yLeft, zTop, 0.0f, relH,
                    0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void emitQuadNormal(
            float x0, float y0, float z0, float u0, float v0,
            float x1, float y1, float z1, float u1, float v1,
            float x2, float y2, float z2, float u2, float v2,
            float x3, float y3, float z3, float u3, float v3,
            float nx, float ny, float nz, float useNormal) {
        emitQuad(x0, y0, z0, u0, v0, x1, y1, z1, u1, v1,
                x2, y2, z2, u2, v2, x3, y3, z3, u3, v3,
                nx, ny, nz, useNormal);
    }

    private float[] buildCameraMvp(Renderable3DScene scene, double aspect) {
        float[] proj = Matrix4f.perspectiveVulkan(scene.getEffectiveFieldOfView(), aspect, 0.2, 100.0);
        float[] view = Matrix4f.multiply(
                Matrix4f.rotateAxis(90.0f, 1.0f, 0.0f, 0.0f),
                Matrix4f.multiply(
                        Matrix4f.rotateAxis(scene.getAngle(), 0.0f, 0.0f, -1.0f),
                        Matrix4f.translate(-scene.getCameraX(), -scene.getCameraY(), -PLAYER_Z)));
        return Matrix4f.multiply(proj, view);
    }

    private void render3DGeometry(
            Renderable3DScene scene,
            float[] mvp,
            int vpX, int vpY, int vpW, int vpH,
            long tilePipeline,
            long wallPipeline,
            long spritePipeline) {
        if (scene.getDynamicLighting()) {
            render3DTilesLit(scene.get3DTiles(), scene, mvp, vpX, vpY, vpW, vpH, tilePipeline);
            render3DWallsLit(scene.getWalls(), scene, mvp, vpX, vpY, vpW, vpH, wallPipeline);
            renderSpritesLit(scene.getSprites(), scene, mvp, vpX, vpY, vpW, vpH, spritePipeline);
        } else {
            render3DTilesUnlit(scene.get3DTiles(), scene.getCeilingZ(),
                    scene.getCameraX(), scene.getCameraY(), scene.getDepthShading(),
                    mvp, vpX, vpY, vpW, vpH, tilePipeline);
            render3DWallsUnlit(scene.getWalls(), scene.getWallHeight(),
                    scene.getCameraX(), scene.getCameraY(), scene.getDepthShading(),
                    mvp, vpX, vpY, vpW, vpH, wallPipeline);
            renderSpritesUnlit(scene.getSprites(),
                    scene.getCameraX(), scene.getCameraY(), scene.getDepthShading(),
                    mvp, vpX, vpY, vpW, vpH, spritePipeline);
        }
    }

    private static float classicShade(float vx, float vy, float vz, float camX, float camY, boolean depthShading) {
        if (!depthShading) {
            return 1.0f;
        }
        float dx = camX - vx;
        float dy = camY - vy;
        float dz = -PLAYER_Z - vz;
        float dist = Math.max((float) Math.sqrt(dx * dx + dy * dy + dz * dz), 0.001f);
        float shade = 0.24f + 0.80f * ((-dz) / dist);
        return Math.min(1.0f, Math.max(0.0f, shade));
    }

    private void render3DTilesUnlit(
            Renderable3DTiles tiles, float ceilingZ,
            float camX, float camY, boolean depthShading,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<Renderable3DTiles.TileCoordinate> coords = tiles.getTileCoordinates();
        if (coords.isEmpty()) {
            return;
        }

        beginBatch(pipeline, getDescriptorSetForTexture(singleColorTexture[tiles.getFloorColor()]),
                mvp, vpX, vpY, vpW, vpH);
        for (Renderable3DTiles.TileCoordinate tile : coords) {
            float tx = tile.x();
            float ty = tile.y();
            float s0 = classicShade(tx + 1.0f, ty, FLOOR_Z, camX, camY, depthShading);
            float s1 = classicShade(tx + 1.0f, ty + 1.0f, FLOOR_Z, camX, camY, depthShading);
            float s2 = classicShade(tx, ty + 1.0f, FLOOR_Z, camX, camY, depthShading);
            float s3 = classicShade(tx, ty, FLOOR_Z, camX, camY, depthShading);
            emitQuadShaded(
                    tx + 1.0f, ty, FLOOR_Z, 0.0f, 1.0f, s0, s0, s0,
                    tx + 1.0f, ty + 1.0f, FLOOR_Z, 1.0f, 1.0f, s1, s1, s1,
                    tx, ty + 1.0f, FLOOR_Z, 1.0f, 0.0f, s2, s2, s2,
                    tx, ty, FLOOR_Z, 0.0f, 0.0f, s3, s3, s3);
        }

        if (!tiles.isOnlyFloor()) {
            beginBatch(pipeline, getDescriptorSetForTexture(singleColorTexture[tiles.getCeilingColor()]),
                    mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DTiles.TileCoordinate tile : coords) {
                float tx = tile.x();
                float ty = tile.y();
                float s0 = classicShade(tx + 1.0f, ty, ceilingZ, camX, camY, depthShading);
                float s1 = classicShade(tx + 1.0f, ty + 1.0f, ceilingZ, camX, camY, depthShading);
                float s2 = classicShade(tx, ty + 1.0f, ceilingZ, camX, camY, depthShading);
                float s3 = classicShade(tx, ty, ceilingZ, camX, camY, depthShading);
                emitQuadShaded(
                        tx + 1.0f, ty, ceilingZ, 0.0f, 1.0f, s0, s0, s0,
                        tx + 1.0f, ty + 1.0f, ceilingZ, 1.0f, 1.0f, s1, s1, s1,
                        tx, ty + 1.0f, ceilingZ, 1.0f, 0.0f, s2, s2, s2,
                        tx, ty, ceilingZ, 0.0f, 0.0f, s3, s3, s3);
            }
        }
    }

    private void render3DWallsUnlit(
            Renderable3DWalls walls, float wallHeight,
            float camX, float camY, boolean depthShading,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<Renderable3DScene.WallVerticalTier> tiers =
                Renderable3DScene.computeWallVerticalTiers(FLOOR_Z, wallHeight);
        for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry : walls.getTextureToWallsMap().entrySet()) {
            beginBatch(pipeline, getDescriptorSetForTexture(entry.getKey()), mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DWalls.WallCoordinate c : entry.getValue()) {
                for (Renderable3DScene.WallVerticalTier tier : tiers) {
                    float s0 = classicShade(c.x1(), c.y1(), tier.bottomZ(), camX, camY, depthShading);
                    float s1 = classicShade(c.x2(), c.y2(), tier.bottomZ(), camX, camY, depthShading);
                    float s2 = classicShade(c.x2(), c.y2(), tier.topZ(), camX, camY, depthShading);
                    float s3 = classicShade(c.x1(), c.y1(), tier.topZ(), camX, camY, depthShading);
                    emitQuadShaded(
                            c.x1(), c.y1(), tier.bottomZ(), 1.0f, tier.bottomV(), s0, s0, s0,
                            c.x2(), c.y2(), tier.bottomZ(), 0.0f, tier.bottomV(), s1, s1, s1,
                            c.x2(), c.y2(), tier.topZ(), 0.0f, tier.topV(), s2, s2, s2,
                            c.x1(), c.y1(), tier.topZ(), 1.0f, tier.topV(), s3, s3, s3);
                }
            }
        }
    }

    private void render3DWallsLit(
            Renderable3DWalls walls, Renderable3DScene scene,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        float ceilingZ = scene.getCeilingZ();
        float wallHeight = scene.getWallHeight();
        List<Renderable3DScene.WallVerticalTier> tiers =
                Renderable3DScene.computeWallVerticalTiers(FLOOR_Z, wallHeight);
        float[] c0 = new float[3];
        float[] c1 = new float[3];
        float[] c2 = new float[3];
        float[] c3 = new float[3];

        for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry : walls.getTextureToWallsMap().entrySet()) {
            beginBatch(pipeline, getDescriptorSetForTexture(entry.getKey()), mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DWalls.WallCoordinate c : entry.getValue()) {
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

                float cx = (x1 + x2) * 0.5f;
                float cy = (y1 + y2) * 0.5f;
                float cz = (FLOOR_Z + ceilingZ) * 0.5f;
                float margin = 1.0f + Math.max(0.0f, wallHeight - 1.0f) * 0.5f;
                boolean nearLight = DynamicLight.isAnyLightNear(cx, cy, cz, margin, lights);
                int subdivU = nearLight ? 4 : 1;

                for (Renderable3DScene.WallVerticalTier tier : tiers) {
                    float tierHeight = tier.bottomZ() - tier.topZ();
                    int subdivV = nearLight ? Math.max(1, Math.round(4.0f * tierHeight)) : 1;
                    float dzTier = tier.topZ() - tier.bottomZ();
                    float dvTier = tier.topV() - tier.bottomV();

                    for (int i = 0; i < subdivU; i++) {
                        float u0 = i / (float) subdivU;
                        float u1 = (i + 1) / (float) subdivU;
                        float wx0 = x1 + dx * u0;
                        float wy0 = y1 + dy * u0;
                        float wx1 = x1 + dx * u1;
                        float wy1 = y1 + dy * u1;
                        for (int j = 0; j < subdivV; j++) {
                            float f0 = j / (float) subdivV;
                            float f1 = (j + 1) / (float) subdivV;
                            float z0 = tier.bottomZ() + dzTier * f0;
                            float z1 = tier.bottomZ() + dzTier * f1;
                            float t0 = tier.bottomV() + dvTier * f0;
                            float t1 = tier.bottomV() + dvTier * f1;

                            DynamicLight.computeVertexLighting(wx0, wy0, z0, nx, ny, 0.0f, true, camX, camY, depthShading, lights, c0);
                            DynamicLight.computeVertexLighting(wx1, wy1, z0, nx, ny, 0.0f, true, camX, camY, depthShading, lights, c1);
                            DynamicLight.computeVertexLighting(wx1, wy1, z1, nx, ny, 0.0f, true, camX, camY, depthShading, lights, c2);
                            DynamicLight.computeVertexLighting(wx0, wy0, z1, nx, ny, 0.0f, true, camX, camY, depthShading, lights, c3);
                            emitQuadShaded(
                                    wx0, wy0, z0, 1.0f - u0, t0, c0[0], c0[1], c0[2],
                                    wx1, wy1, z0, 1.0f - u1, t0, c1[0], c1[1], c1[2],
                                    wx1, wy1, z1, 1.0f - u1, t1, c2[0], c2[1], c2[2],
                                    wx0, wy0, z1, 1.0f - u0, t1, c3[0], c3[1], c3[2]);
                        }
                    }
                }
            }
        }
    }

    private void render3DTilesLit(
            Renderable3DTiles tiles, Renderable3DScene scene,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        List<Renderable3DTiles.TileCoordinate> coords = tiles.getTileCoordinates();
        if (coords.isEmpty()) {
            return;
        }

        beginBatch(pipeline, getDescriptorSetForTexture(singleColorTexture[tiles.getFloorColor()]),
                mvp, vpX, vpY, vpW, vpH);
        for (Renderable3DTiles.TileCoordinate tile : coords) {
            float tx = tile.x();
            float ty = tile.y();
            int subdiv = DynamicLight.isAnyLightNear(tx + 0.5f, ty + 0.5f, FLOOR_Z, 1.0f, lights) ? 4 : 1;
            emitLitHorizontalTile(tx, ty, FLOOR_Z, 0.0f, 0.0f, -1.0f, subdiv, camX, camY, depthShading, lights);
        }

        if (!tiles.isOnlyFloor()) {
            float ceilingZ = scene.getCeilingZ();
            beginBatch(pipeline, getDescriptorSetForTexture(singleColorTexture[tiles.getCeilingColor()]),
                    mvp, vpX, vpY, vpW, vpH);
            for (Renderable3DTiles.TileCoordinate tile : coords) {
                float tx = tile.x();
                float ty = tile.y();
                int subdiv = DynamicLight.isAnyLightNear(tx + 0.5f, ty + 0.5f, ceilingZ, 1.0f, lights) ? 4 : 1;
                emitLitHorizontalTile(tx, ty, ceilingZ, 0.0f, 0.0f, 1.0f, subdiv, camX, camY, depthShading, lights);
            }
        }
    }

    private void emitLitHorizontalTile(
            float tileX, float tileY, float z,
            float nx, float ny, float nz,
            int subdiv, float camX, float camY,
            boolean depthShading, List<DynamicLight> lights) {
        float[] c0 = new float[3];
        float[] c1 = new float[3];
        float[] c2 = new float[3];
        float[] c3 = new float[3];
        for (int i = 0; i < subdiv; i++) {
            float u0 = i / (float) subdiv;
            float u1 = (i + 1) / (float) subdiv;
            float x0 = tileX + u0;
            float x1 = tileX + u1;
            for (int j = 0; j < subdiv; j++) {
                float v0 = j / (float) subdiv;
                float v1 = (j + 1) / (float) subdiv;
                float y0 = tileY + v0;
                float y1 = tileY + v1;

                DynamicLight.computeVertexLighting(x1, y0, z, nx, ny, nz, true, camX, camY, depthShading, lights, c0);
                DynamicLight.computeVertexLighting(x1, y1, z, nx, ny, nz, true, camX, camY, depthShading, lights, c1);
                DynamicLight.computeVertexLighting(x0, y1, z, nx, ny, nz, true, camX, camY, depthShading, lights, c2);
                DynamicLight.computeVertexLighting(x0, y0, z, nx, ny, nz, true, camX, camY, depthShading, lights, c3);
                emitQuadShaded(
                        x1, y0, z, v0, u1, c0[0], c0[1], c0[2],
                        x1, y1, z, v1, u1, c1[0], c1[1], c1[2],
                        x0, y1, z, v1, u0, c2[0], c2[1], c2[2],
                        x0, y0, z, v0, u0, c3[0], c3[1], c3[2]);
            }
        }
    }

    private void renderSpritesUnlit(
            RenderableSprites renderableSprites,
            float camX, float camY, boolean depthShading,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<RenderableSprites.RenderableSprite> sprites = renderableSprites.getSprites();
        for (RenderableSprites.RenderableSprite sprite : sprites) {
            float s = classicShade(sprite.offsetX, sprite.offsetY, PLAYER_Z, camX, camY, depthShading);
            emitSpriteQuad(sprite, renderableSprites.getAngle(), s, s, s, mvp, vpX, vpY, vpW, vpH, pipeline);
        }
    }

    private void renderSpritesLit(
            RenderableSprites renderableSprites, Renderable3DScene scene,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        float[] rgb = new float[3];

        for (RenderableSprites.RenderableSprite sprite : renderableSprites.getSprites()) {
            DynamicLight.computeVertexLighting(sprite.offsetX, sprite.offsetY, PLAYER_Z,
                    0.0f, 0.0f, 0.0f, false, camX, camY, depthShading, lights, rgb);
            emitSpriteQuad(sprite, renderableSprites.getAngle(), rgb[0], rgb[1], rgb[2],
                    mvp, vpX, vpY, vpW, vpH, pipeline);
        }
    }

    private void emitSpriteQuad(
            RenderableSprites.RenderableSprite sprite,
            float billBoardAngle,
            float r, float g, float b,
            float[] mvp, int vpX, int vpY, int vpW, int vpH, long pipeline) {
        Picture picture = sprite.picture;
        if (picture == null) {
            return;
        }
        float angleDeg = switch (sprite.orientation) {
            case ROTATED_TOWARDS_PLAYER -> billBoardAngle;
            case ISOMETRIC -> 315.0f;
            case ALONG_Y_AXIS -> 90.0f;
            case ALONG_X_AXIS -> 0.0f;
        };
        double rad = Math.toRadians(angleDeg);
        float cos = (float) Math.cos(rad);
        float sin = (float) Math.sin(rad);

        float halfWidth = (float) picture.getImageWidth() / 128.0f;
        float topZ = CEILING_Z + ((float) picture.getImageHeight() / 64.0f) * (FLOOR_Z - CEILING_Z);
        float zOffset = (sprite.orientation == RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER)
                ? 0.0625f : 0.0f;

        float xLeft = sprite.offsetX - halfWidth * cos;
        float yLeft = sprite.offsetY - halfWidth * sin;
        float xRight = sprite.offsetX + halfWidth * cos;
        float yRight = sprite.offsetY + halfWidth * sin;
        float zBottom = CEILING_Z + zOffset;
        float zTop = topZ + zOffset;

        float relW = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
        float relH = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

        beginBatch(pipeline, getDescriptorSetForTexture(picture.getTextureId()), mvp, vpX, vpY, vpW, vpH);
        emitQuad(
                xLeft, yLeft, zBottom, 0.0f, 0.0f,
                xRight, yRight, zBottom, relW, 0.0f,
                xRight, yRight, zTop, relW, relH,
                xLeft, yLeft, zTop, 0.0f, relH,
                r, g, b, 1.0f);
    }

    // -------------------------------------------------------------------------
    // Automaps
    // -------------------------------------------------------------------------

    @Override
    public void renderAutoMapTopDown(RenderableAutoMapTopDown autoMapTopDown) {
        if (!frameActive) {
            return;
        }
        ensureMainRenderPassActive();

        int wallsScaleFactor = autoMapTopDown.getTileSize() / 16;
        Matrix4f.ViewportRect vp = computeActiveViewport(
                autoMapTopDown.getAspectRatio(), autoMapTopDown.getOriginal3DViewArea());
        float[] mvp = computeTopDownMvp(
                autoMapTopDown.getAspectRatio(), autoMapTopDown.getOriginal3DViewArea(), wallsScaleFactor);

        int tileSize = autoMapTopDown.getTileSize();
        renderTopDownFloorTiles(autoMapTopDown.getFloorTiles(), tileSize, mvp, vp);
        renderTopDownFloorTiles(autoMapTopDown.getBorderTiles(), tileSize, mvp, vp);

        for (Map.Entry<Picture, List<RenderableAutoMapTopDown.PictureCoordinate>> pair : autoMapTopDown.getPictures().entrySet()) {
            Picture pic = pair.getKey();
            int w = pic.getImageWidth();
            int h = pic.getImageHeight();
            float relW = (float) w / (float) pic.getTextureWidth();
            float relH = (float) h / (float) pic.getTextureHeight();
            beginBatch(pipeline2DBlend, getDescriptorSetForTexture(pic.getTextureId()),
                    mvp, vp.x(), vp.y(), vp.width(), vp.height());
            for (RenderableAutoMapTopDown.PictureCoordinate c : pair.getValue()) {
                int ox = c.x();
                int oy = c.y();
                emitQuad(
                        ox, oy + h, 0.0f, 0.0f, relH,
                        ox + w, oy + h, 0.0f, relW, relH,
                        ox + w, oy, 0.0f, relW, 0.0f,
                        ox, oy, 0.0f, 0.0f, 0.0f,
                        1.0f, 1.0f, 1.0f, 1.0f);
            }
        }

        renderTilesInViewport(autoMapTopDown.getTilesSize16(), mvp, vp);
        renderTilesInViewport(autoMapTopDown.getTilesSize16Masked(), mvp, vp);

        int border = tileSize / 4;
        int capW = tileSize - (2 * border);
        for (Map.Entry<Integer, List<RenderableAutoMapTopDown.PictureCoordinate>> pair : autoMapTopDown.getWallCaps().entrySet()) {
            beginBatch(pipeline2DBlend, getDescriptorSetForTexture(singleColorTexture[pair.getKey()]),
                    mvp, vp.x(), vp.y(), vp.width(), vp.height());
            for (RenderableAutoMapTopDown.PictureCoordinate c : pair.getValue()) {
                int x = c.x();
                int y = c.y();
                emitQuad(
                        x, y + capW, 0.0f, 0.0f, 1.0f,
                        x + capW, y + capW, 0.0f, 1.0f, 1.0f,
                        x + capW, y, 0.0f, 1.0f, 0.0f,
                        x, y, 0.0f, 0.0f, 0.0f,
                        1.0f, 1.0f, 1.0f, 1.0f);
            }
        }

        if (autoMapTopDown.getTileSize() == 64) {
            int markerColor = getAutomapPlayerMarkerColor(autoMapTopDown.getFloorTiles().getFloorColor());
            float px = (autoMapTopDown.getPlayerX() - autoMapTopDown.getOriginX()) * 64.0f;
            float py = (autoMapTopDown.getPlayerY() - autoMapTopDown.getOriginY()) * 64.0f;
            float[] arrowMvp = Matrix4f.multiply(mvp,
                    Matrix4f.multiply(
                            Matrix4f.translate(px, py, 0.0f),
                            Matrix4f.rotateAxis(autoMapTopDown.getPlayerAngle(), 0.0f, 0.0f, 1.0f)));
            beginBatch(pipeline2DBlend, getDescriptorSetForTexture(singleColorTexture[markerColor]),
                    arrowMvp, vp.x(), vp.y(), vp.width(), vp.height());
            emitQuad(
                    6.4f, 25.6f, 0.0f, 0.0f, 1.0f,
                    -6.4f, 25.6f, 0.0f, 1.0f, 1.0f,
                    -6.4f, 0.0f, 0.0f, 1.0f, 0.0f,
                    6.4f, 0.0f, 0.0f, 0.0f, 0.0f,
                    1.0f, 1.0f, 1.0f, 1.0f);
            emitTriangle(
                    25.6f, 0.0f, 0.0f, 0.0f, 1.0f,
                    0.0f, -25.6f, 0.0f, 1.0f, 1.0f,
                    -25.6f, 0.0f, 0.0f, 1.0f, 0.0f,
                    1.0f, 1.0f, 1.0f, 1.0f);

            mvp = computeTopDownMvp(
                    autoMapTopDown.getAspectRatio(), autoMapTopDown.getOriginal3DViewArea(), 2);
        }

        renderTextInViewport(autoMapTopDown.getText(), mvp, vp);
    }

    @Override
    public void renderAutoMapIso(RenderableAutoMapIso autoMapIso) {
        if (!frameActive) {
            return;
        }
        ensureMainRenderPassActive();

        Matrix4f.ViewportRect vp = computeActiveViewport(
                autoMapIso.getAspectRatio(), autoMapIso.getOriginal3DViewArea());
        double x = autoMapIso.getOriginX() + 9.0;
        double y = autoMapIso.getOriginY() + 9.0;
        double z = -1.0;
        double dist = Math.sqrt(1.0 / 3.0);
        float xScale = (float) vp.width() / (float) Math.max(1, vp.height()) * 6.0f;
        float[] isoMvp = Matrix4f.multiply(
                Matrix4f.orthoVulkan(-xScale, xScale, -4.0, 4.0, -20.0, 20.0),
                Matrix4f.lookAt(dist + x, dist + y, z - dist, x, y, z, 0.0, 0.0, -1.0));

        render3DTilesUnlit(autoMapIso.getFloorTiles(), CEILING_Z, 0.0f, 0.0f, false,
                isoMvp, vp.x(), vp.y(), vp.width(), vp.height(), pipeline3DTileNoWrite);
        render3DWallsUnlit(autoMapIso.getWalls(), Renderable3DScene.WALL_HEIGHT_NORMAL, 0.0f, 0.0f, false,
                isoMvp, vp.x(), vp.y(), vp.width(), vp.height(), pipeline3DWallCull);

        for (Map.Entry<Integer, List<RenderableAutoMapIso.QuadCoordinates>> cap : autoMapIso.getWallCaps().entrySet()) {
            beginBatch(pipeline3DWallCull, getDescriptorSetForTexture(singleColorTexture[cap.getKey()]),
                    isoMvp, vp.x(), vp.y(), vp.width(), vp.height());
            for (RenderableAutoMapIso.QuadCoordinates c : cap.getValue()) {
                emitQuad(
                        c.x1(), c.y1(), CEILING_Z, 1.0f, 1.0f,
                        c.x2(), c.y2(), CEILING_Z, 0.0f, 1.0f,
                        c.x3(), c.y3(), CEILING_Z, 0.0f, 0.0f,
                        c.x4(), c.y4(), CEILING_Z, 1.0f, 0.0f,
                        1.0f, 1.0f, 1.0f, 1.0f);
            }
        }

        renderSpritesUnlit(autoMapIso.getSprites(), 0.0f, 0.0f, false,
                isoMvp, vp.x(), vp.y(), vp.width(), vp.height(), pipeline3DSpriteBlend);

        int markerColor = getAutomapPlayerMarkerColor(autoMapIso.getFloorTiles().getFloorColor());
        float[] arrowMvp = Matrix4f.multiply(isoMvp,
                Matrix4f.multiply(
                        Matrix4f.translate(autoMapIso.getPlayerX(), autoMapIso.getPlayerY(), CEILING_Z),
                        Matrix4f.rotateAxis(autoMapIso.getPlayerAngle(), 0.0f, 0.0f, 1.0f)));
        beginBatch(pipeline3DSolidNoCull, getDescriptorSetForTexture(singleColorTexture[markerColor]),
                arrowMvp, vp.x(), vp.y(), vp.width(), vp.height());
        emitQuad(
                0.1f, 0.4f, 0.0f, 0.0f, 1.0f,
                -0.1f, 0.4f, 0.0f, 1.0f, 1.0f,
                -0.1f, 0.0f, 0.0f, 1.0f, 0.0f,
                0.1f, 0.0f, 0.0f, 0.0f, 0.0f,
                1.0f, 1.0f, 1.0f, 1.0f);
        emitTriangle(
                0.4f, 0.0f, 0.0f, 0.0f, 1.0f,
                0.0f, -0.4f, 0.0f, 1.0f, 1.0f,
                -0.4f, 0.0f, 0.0f, 1.0f, 0.0f,
                1.0f, 1.0f, 1.0f, 1.0f);

        double tx = (autoMapIso.getOriginX() + 9.0) * 32.0;
        double ty = (autoMapIso.getOriginY() + 9.0) * 32.0;
        float[] textMvp = Matrix4f.multiply(
                Matrix4f.orthoVulkan(-xScale * 32.0, xScale * 32.0, -128.0, 128.0, -640.0, 640.0),
                Matrix4f.lookAt(dist + tx, dist + ty, z - dist, tx, ty, z, 0.0, 0.0, -1.0));
        renderTextInViewport(autoMapIso.getText(), textMvp, vp);
    }

    private Matrix4f.ViewportRect computeActiveViewport(float aspectRatio, ViewPorts.ViewPortRect3D originalArea) {
        ViewPorts.ViewPortRect3D glRect = ViewPorts.get3D(swapchainWidth, swapchainHeight, aspectRatio, originalArea);
        return Matrix4f.glViewportToVulkan(
                glRect.left, glRect.bottom, glRect.width, glRect.height, swapchainWidth, swapchainHeight);
    }

    private float[] computeTopDownMvp(float aspectRatio, ViewPorts.ViewPortRect3D originalArea, int scale) {
        ViewPorts.ViewPortRect3D rect = ViewPorts.get3D(swapchainWidth, swapchainHeight, aspectRatio, originalArea);
        ViewPorts.ViewPortRect2D rect2D = ViewPorts.getOrtho2D(swapchainWidth, swapchainHeight, false);
        double additionalMargin = (rect.left == 0) ? rect2D.right() - rect2D.left() - 320.0 : 0.0;
        double orthoRight = ((double) originalArea.width + additionalMargin) * (double) scale;
        double orthoBottom = (double) (originalArea.bottom * scale);
        return Matrix4f.ortho2DVulkan(0.0, orthoRight, orthoBottom, 0.0);
    }

    private void renderTopDownFloorTiles(Renderable3DTiles tiles, int tileSize, float[] mvp, Matrix4f.ViewportRect vp) {
        if (tiles.getTileCoordinates().isEmpty()) {
            return;
        }
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(singleColorTexture[tiles.getFloorColor()]),
                mvp, vp.x(), vp.y(), vp.width(), vp.height());
        for (Renderable3DTiles.TileCoordinate t : tiles.getTileCoordinates()) {
            int x = t.x();
            int y = t.y();
            emitQuad(
                    x, y + tileSize, 0.0f, 0.0f, 1.0f,
                    x + tileSize, y + tileSize, 0.0f, 1.0f, 1.0f,
                    x + tileSize, y, 0.0f, 1.0f, 0.0f,
                    x, y, 0.0f, 0.0f, 0.0f,
                    1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    private void renderTilesInViewport(RenderableTiles renderableTiles, float[] mvp, Matrix4f.ViewportRect vp) {
        List<RenderableTiles.RenderableTile> tiles = renderableTiles.getTiles();
        if (tiles.isEmpty()) {
            return;
        }
        TextureAtlas atlas = renderableTiles.getTextureAtlas();
        int imageWidth = atlas.getImageWidth();
        int imageHeight = atlas.getImageWidth();
        float relW = atlas.getImageRelativeWidth();
        float relH = atlas.getImageRelativeHeight();
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(atlas.getTextureId()),
                mvp, vp.x(), vp.y(), vp.width(), vp.height());
        for (RenderableTiles.RenderableTile tile : tiles) {
            int ox = tile.offsetX();
            int oy = tile.offsetY();
            float u0 = atlas.getImageRelativeOffsetX(tile.imageIndex());
            float v0 = atlas.getImageRelativeOffsetY(tile.imageIndex());
            emitQuad(
                    ox + imageWidth, oy + imageHeight, 0.0f, u0 + relW, v0 + relH,
                    ox, oy + imageHeight, 0.0f, u0, v0 + relH,
                    ox, oy, 0.0f, u0, v0,
                    ox + imageWidth, oy, 0.0f, u0 + relW, v0,
                    1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    private void renderTextInViewport(RenderableText renderableText, float[] mvp, Matrix4f.ViewportRect vp) {
        List<RenderableText.RenderableCharacter> chars = renderableText.getText();
        if (chars.isEmpty()) {
            return;
        }
        Font font = renderableText.getFont();
        TextureAtlas atlas = font.getTextureAtlas();
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(atlas.getTextureId()),
                mvp, vp.x(), vp.y(), vp.width(), vp.height());
        for (RenderableText.RenderableCharacter ch : chars) {
            EgaColor.RgbColor c = EgaColor.egaToRgb(ch.color());
            float r = c.red() / 256.0f;
            float g = c.green() / 256.0f;
            float b = c.blue() / 256.0f;
            int idx = ch.imageIndex() & 0xFF;
            int ox = ch.offsetX();
            int oy = ch.offsetY();
            int cw = font.getCharacterWidth(idx);
            int chH = atlas.getImageHeight();
            float th = atlas.getImageRelativeHeight();
            float tw = atlas.getImageRelativeWidth() * ((float) cw / (float) atlas.getImageWidth());
            float u0 = atlas.getImageRelativeOffsetX(idx);
            float v0 = atlas.getImageRelativeOffsetY(idx);
            emitQuad(
                    ox, oy + chH, 0.0f, u0, v0 + th,
                    ox + cw, oy + chH, 0.0f, u0 + tw, v0 + th,
                    ox + cw, oy, 0.0f, u0 + tw, v0,
                    ox, oy, 0.0f, u0, v0,
                    r, g, b, 1.0f);
        }
    }

    // -------------------------------------------------------------------------
    // Screen Capture (Fizzle Fade)
    // -------------------------------------------------------------------------

    @Override
    public Picture getScreenCapture(int textureId) {
        if (!initialized || destroyed) {
            return null;
        }
        screenCapturePixels = new byte[CAPTURE_WIDTH * CAPTURE_HEIGHT * 4];
        if (swapchainSupportsTransferSrc && lastPresentedImageIndex >= 0
                && lastPresentedImageIndex < swapchainImages.length) {
            try {
                captureSwapchainImage(swapchainImages[lastPresentedImageIndex], screenCapturePixels);
            } catch (Exception e) {
                fillOpaqueBlack(screenCapturePixels);
            }
        } else {
            fillOpaqueBlack(screenCapturePixels);
        }

        screenCaptureTextureId = (textureId == 0) ? generateTextureId() : textureId;
        uploadRawRgbaTexture(CAPTURE_WIDTH, CAPTURE_HEIGHT, screenCapturePixels, screenCaptureTextureId);
        screenCaptureDirty = false;
        return new Picture(screenCaptureTextureId, CAPTURE_WIDTH, CAPTURE_HEIGHT, CAPTURE_WIDTH, CAPTURE_HEIGHT);
    }

    private static void fillOpaqueBlack(byte[] rgba) {
        Arrays.fill(rgba, (byte) 0);
        for (int i = 3; i < rgba.length; i += 4) {
            rgba[i] = (byte) 255;
        }
    }

    private void captureSwapchainImage(long srcImage, byte[] dstRgba) {
        VK10.vkQueueWaitIdle(graphicsQueue);
        long[] dstImg = new long[1];
        long[] dstMem = new long[1];
        createImage(CAPTURE_WIDTH, CAPTURE_HEIGHT,
                VK10.VK_FORMAT_R8G8B8A8_UNORM,
                VK10.VK_IMAGE_TILING_LINEAR,
                VK10.VK_IMAGE_USAGE_TRANSFER_DST_BIT,
                VK10.VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT | VK10.VK_MEMORY_PROPERTY_HOST_COHERENT_BIT,
                dstImg, dstMem);

        VkCommandBuffer cmd = beginSingleTimeCommands();
        transitionImageLayout(cmd, srcImage,
                KHRSwapchain.VK_IMAGE_LAYOUT_PRESENT_SRC_KHR,
                VK10.VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        transitionImageLayout(cmd, dstImg[0],
                VK10.VK_IMAGE_LAYOUT_UNDEFINED,
                VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageBlit.Buffer blit = VkImageBlit.calloc(1, stack);
            blit.srcSubresource().aspectMask(VK10.VK_IMAGE_ASPECT_COLOR_BIT).layerCount(1);
            blit.srcOffsets(0).set(0, 0, 0);
            blit.srcOffsets(1).set(swapchainWidth, swapchainHeight, 1);
            blit.dstSubresource().aspectMask(VK10.VK_IMAGE_ASPECT_COLOR_BIT).layerCount(1);
            blit.dstOffsets(0).set(0, 0, 0);
            blit.dstOffsets(1).set(CAPTURE_WIDTH, CAPTURE_HEIGHT, 1);
            VK10.vkCmdBlitImage(cmd,
                    srcImage, VK10.VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL,
                    dstImg[0], VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL,
                    blit, VK10.VK_FILTER_NEAREST);
        }

        transitionImageLayout(cmd, dstImg[0],
                VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL,
                VK10.VK_IMAGE_LAYOUT_GENERAL,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        transitionImageLayout(cmd, srcImage,
                VK10.VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL,
                KHRSwapchain.VK_IMAGE_LAYOUT_PRESENT_SRC_KHR,
                VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        endSingleTimeCommands(cmd);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageSubresourceHelper sub = new VkImageSubresourceHelper();
            long rowPitch = sub.getRowPitch(device, dstImg[0], stack);
            PointerBuffer ppData = stack.mallocPointer(1);
            checkVk(VK10.vkMapMemory(device, dstMem[0], 0, rowPitch * CAPTURE_HEIGHT, 0, ppData), "vkMapMemory");
            ByteBuffer mapped = ppData.getByteBuffer(0, (int) (rowPitch * CAPTURE_HEIGHT));
            for (int y = 0; y < CAPTURE_HEIGHT; y++) {
                int srcRow = (int) (y * rowPitch);
                int dstRow = y * CAPTURE_WIDTH * 4;
                for (int x = 0; x < CAPTURE_WIDTH * 4; x++) {
                    dstRgba[dstRow + x] = mapped.get(srcRow + x);
                }
                for (int x = 3; x < CAPTURE_WIDTH * 4; x += 4) {
                    dstRgba[dstRow + x] = (byte) 255;
                }
            }
            VK10.vkUnmapMemory(device, dstMem[0]);
        }

        VK10.vkDestroyImage(device, dstImg[0], null);
        VK10.vkFreeMemory(device, dstMem[0], null);
    }

    private static final class VkImageSubresourceHelper {
        long getRowPitch(VkDevice device, long image, MemoryStack stack) {
            org.lwjgl.vulkan.VkImageSubresource sub = org.lwjgl.vulkan.VkImageSubresource.calloc(stack)
                    .aspectMask(VK10.VK_IMAGE_ASPECT_COLOR_BIT)
                    .mipLevel(0)
                    .arrayLayer(0);
            org.lwjgl.vulkan.VkSubresourceLayout layout = org.lwjgl.vulkan.VkSubresourceLayout.calloc(stack);
            VK10.vkGetImageSubresourceLayout(device, image, sub, layout);
            return layout.rowPitch();
        }
    }

    @Override
    public void removePixelsFromScreenCapture(List<PixelCoord> coordinates) {
        if (coordinates == null || coordinates.isEmpty()) {
            return;
        }
        for (PixelCoord coord : coordinates) {
            int x = coord.x();
            int y = coord.y();
            if (x >= 0 && x < CAPTURE_WIDTH && y >= 0 && y < CAPTURE_HEIGHT) {
                int alphaIdx = (y * CAPTURE_WIDTH + x) * 4 + 3;
                screenCapturePixels[alphaIdx] = 0;
                screenCaptureDirty = true;
            }
        }
    }

    @Override
    public void renderScreenCapture(Picture screenCapture) {
        if (screenCapture == null || !frameActive) {
            return;
        }
        if (screenCaptureDirty && screenCaptureTextureId != 0) {
            uploadRawRgbaTexture(CAPTURE_WIDTH, CAPTURE_HEIGHT, screenCapturePixels, screenCaptureTextureId);
            screenCaptureDirty = false;
        }
        ensureMainRenderPassActive();
        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(swapchainWidth, swapchainHeight, false);
        beginBatch(pipeline2DBlend, getDescriptorSetForTexture(screenCapture.getTextureId()),
                active2DMvp(), active2DVpX, active2DVpY, active2DVpW, active2DVpH);
        emitQuad(
                (float) rect.left(), (float) rect.bottom(), 0.0f, 0.0f, 1.0f,
                (float) rect.right(), (float) rect.bottom(), 0.0f, 1.0f, 1.0f,
                (float) rect.right(), (float) rect.top(), 0.0f, 1.0f, 0.0f,
                (float) rect.left(), (float) rect.top(), 0.0f, 0.0f, 0.0f,
                1.0f, 1.0f, 1.0f, 1.0f);
    }

    // -------------------------------------------------------------------------
    // Capabilities
    // -------------------------------------------------------------------------

    @Override
    public String getGraphicsApiVersion() {
        return graphicsApiVersion;
    }

    @Override
    public String getGraphicsAdapterVendor() {
        return graphicsAdapterVendor;
    }

    @Override
    public String getGraphicsAdapterModel() {
        return graphicsAdapterModel;
    }

    @Override
    public boolean isVSyncSupported() {
        return true;
    }

    @Override
    public boolean isOriginalScreenResolutionSupported() {
        return true;
    }

    @Override
    public boolean isRayTracingSupported() {
        return rayTracingSupported;
    }

    // -------------------------------------------------------------------------
    // Batching helpers
    // -------------------------------------------------------------------------

    private void resetBoundState() {
        boundPipeline = VK10.VK_NULL_HANDLE;
        boundDescriptorSet = VK10.VK_NULL_HANDLE;
        boundRtDescriptorSet = VK10.VK_NULL_HANDLE;
        boundVpX = -1;
        boundVpY = -1;
        boundVpW = -1;
        boundVpH = -1;
        boundMvp = null;
    }

    private void ensureMainRenderPassActive() {
        if (!frameActive || mainRenderPassActive) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkClearValue.Buffer clearValues = VkClearValue.calloc(2, stack);
            clearValues.get(0).color().float32(stack.floats(0.0f, 0.0f, 0.0f, 1.0f));
            clearValues.get(1).depthStencil().set(1.0f, 0);

            VkRenderPassBeginInfo rpBegin = VkRenderPassBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_BEGIN_INFO)
                    .renderPass(mainRenderPass)
                    .framebuffer(swapchainFramebuffers[currentImageIndex])
                    .pClearValues(clearValues);
            rpBegin.renderArea().offset().set(0, 0);
            rpBegin.renderArea().extent().set(swapchainWidth, swapchainHeight);

            VK10.vkCmdBeginRenderPass(commandBuffers[currentFrame], rpBegin, VK10.VK_SUBPASS_CONTENTS_INLINE);
            resetBoundState();
            batchPipeline = VK10.VK_NULL_HANDLE;
            batchVertexCount = 0;
            mainRenderPassActive = true;
        }
    }

    private void beginBatch(
            long pipeline, long descriptorSet, float[] mvp, int vpX, int vpY, int vpW, int vpH) {
        beginBatch(pipeline, pipelineLayout, descriptorSet, VK10.VK_NULL_HANDLE, mvp, vpX, vpY, vpW, vpH);
    }

    private void beginBatch(
            long pipeline, long layout, long descriptorSet, long rtDescriptorSet,
            float[] mvp, int vpX, int vpY, int vpW, int vpH) {
        if (batchVertexCount > 0
                && (batchPipeline != pipeline
                || batchPipelineLayout != layout
                || batchDescriptorSet != descriptorSet
                || batchRtDescriptorSet != rtDescriptorSet
                || batchVpX != vpX || batchVpY != vpY || batchVpW != vpW || batchVpH != vpH
                || !Arrays.equals(batchMvp, mvp))) {
            flushBatch();
        }
        if (batchVertexCount == 0) {
            batchPipeline = pipeline;
            batchPipelineLayout = layout;
            batchDescriptorSet = descriptorSet;
            batchRtDescriptorSet = rtDescriptorSet;
            System.arraycopy(mvp, 0, batchMvp, 0, 16);
            batchVpX = vpX;
            batchVpY = vpY;
            batchVpW = vpW;
            batchVpH = vpH;
            batchFirstVertex = frameVertexCursor;
        }
    }

    private void flushBatch() {
        if (!frameActive || batchVertexCount == 0 || batchPipeline == VK10.VK_NULL_HANDLE) {
            return;
        }
        long activeLayout = (batchPipelineLayout != VK10.VK_NULL_HANDLE) ? batchPipelineLayout : pipelineLayout;
        VkCommandBuffer cmd = commandBuffers[currentFrame];
        try (MemoryStack stack = MemoryStack.stackPush()) {
            if (batchPipeline != boundPipeline) {
                VK10.vkCmdBindPipeline(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, batchPipeline);
                boundPipeline = batchPipeline;
                boundMvp = null;
            }
            if (batchVpX != boundVpX || batchVpY != boundVpY || batchVpW != boundVpW || batchVpH != boundVpH) {
                VkViewport.Buffer viewport = VkViewport.calloc(1, stack)
                        .x(batchVpX).y(batchVpY).width(batchVpW).height(batchVpH)
                        .minDepth(0.0f).maxDepth(1.0f);
                VK10.vkCmdSetViewport(cmd, 0, viewport);

                VkRect2D.Buffer scissor = VkRect2D.calloc(1, stack);
                scissor.offset().set(batchVpX, batchVpY);
                scissor.extent().set(batchVpW, batchVpH);
                VK10.vkCmdSetScissor(cmd, 0, scissor);

                boundVpX = batchVpX;
                boundVpY = batchVpY;
                boundVpW = batchVpW;
                boundVpH = batchVpH;
            }
            if (boundMvp == null || !Arrays.equals(boundMvp, batchMvp)) {
                FloatBuffer mvpBuf = stack.mallocFloat(16);
                mvpBuf.put(batchMvp).flip();
                VK10.vkCmdPushConstants(cmd, activeLayout, VK10.VK_SHADER_STAGE_VERTEX_BIT, 0, mvpBuf);
                boundMvp = Matrix4f.copy(batchMvp);
            }
            if (batchDescriptorSet != VK10.VK_NULL_HANDLE
                    && (batchDescriptorSet != boundDescriptorSet || batchRtDescriptorSet != boundRtDescriptorSet)) {
                if (batchRtDescriptorSet != VK10.VK_NULL_HANDLE) {
                    VK10.vkCmdBindDescriptorSets(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, activeLayout,
                            0, stack.longs(batchDescriptorSet, batchRtDescriptorSet), null);
                } else {
                    VK10.vkCmdBindDescriptorSets(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, activeLayout,
                            0, stack.longs(batchDescriptorSet), null);
                }
                boundDescriptorSet = batchDescriptorSet;
                boundRtDescriptorSet = batchRtDescriptorSet;
            }

            VK10.vkCmdBindVertexBuffers(cmd, 0, stack.longs(vertexBuffers[currentFrame]), stack.longs(0L));
            VK10.vkCmdDraw(cmd, batchVertexCount, 1, batchFirstVertex, 0);
        }
        batchVertexCount = 0;
    }

    private void emitVertex(float x, float y, float z, float u, float v, float r, float g, float b, float a) {
        if (frameVertexCursor >= MAX_VERTICES_PER_FRAME) {
            return;
        }
        ByteBuffer buf = vertexBufferMapped[currentFrame];
        int offset = frameVertexCursor * VERTEX_STRIDE;
        buf.putFloat(offset, x);
        buf.putFloat(offset + 4, y);
        buf.putFloat(offset + 8, z);
        buf.putFloat(offset + 12, u);
        buf.putFloat(offset + 16, v);
        buf.putFloat(offset + 20, r);
        buf.putFloat(offset + 24, g);
        buf.putFloat(offset + 28, b);
        buf.putFloat(offset + 32, a);
        frameVertexCursor++;
        batchVertexCount++;
    }

    private void emitTriangle(
            float x0, float y0, float z0, float u0, float v0,
            float x1, float y1, float z1, float u1, float v1,
            float x2, float y2, float z2, float u2, float v2,
            float r, float g, float b, float a) {
        if (frameVertexCursor + 3 > MAX_VERTICES_PER_FRAME) {
            return;
        }
        emitVertex(x0, y0, z0, u0, v0, r, g, b, a);
        emitVertex(x1, y1, z1, u1, v1, r, g, b, a);
        emitVertex(x2, y2, z2, u2, v2, r, g, b, a);
    }

    private void emitQuad(
            float x0, float y0, float z0, float u0, float v0,
            float x1, float y1, float z1, float u1, float v1,
            float x2, float y2, float z2, float u2, float v2,
            float x3, float y3, float z3, float u3, float v3,
            float r, float g, float b, float a) {
        if (frameVertexCursor + 6 > MAX_VERTICES_PER_FRAME) {
            return;
        }
        emitVertex(x0, y0, z0, u0, v0, r, g, b, a);
        emitVertex(x1, y1, z1, u1, v1, r, g, b, a);
        emitVertex(x2, y2, z2, u2, v2, r, g, b, a);
        emitVertex(x0, y0, z0, u0, v0, r, g, b, a);
        emitVertex(x2, y2, z2, u2, v2, r, g, b, a);
        emitVertex(x3, y3, z3, u3, v3, r, g, b, a);
    }

    private void emitQuadShaded(
            float x0, float y0, float z0, float u0, float v0, float r0, float g0, float b0,
            float x1, float y1, float z1, float u1, float v1, float r1, float g1, float b1,
            float x2, float y2, float z2, float u2, float v2, float r2, float g2, float b2,
            float x3, float y3, float z3, float u3, float v3, float r3, float g3, float b3) {
        if (frameVertexCursor + 6 > MAX_VERTICES_PER_FRAME) {
            return;
        }
        emitVertex(x0, y0, z0, u0, v0, r0, g0, b0, 1.0f);
        emitVertex(x1, y1, z1, u1, v1, r1, g1, b1, 1.0f);
        emitVertex(x2, y2, z2, u2, v2, r2, g2, b2, 1.0f);
        emitVertex(x0, y0, z0, u0, v0, r0, g0, b0, 1.0f);
        emitVertex(x2, y2, z2, u2, v2, r2, g2, b2, 1.0f);
        emitVertex(x3, y3, z3, u3, v3, r3, g3, b3, 1.0f);
    }

    // -------------------------------------------------------------------------
    // Vulkan initialization & resource management
    // -------------------------------------------------------------------------

    private void createInstance() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            PointerBuffer glfwExts = GLFWVulkan.glfwGetRequiredInstanceExtensions();
            if (glfwExts == null) {
                throw new IllegalStateException("GLFW did not report required Vulkan instance extensions");
            }
            List<String> extNames = new ArrayList<>();
            for (int i = 0; i < glfwExts.remaining(); i++) {
                extNames.add(glfwExts.getStringUTF8(i));
            }
            boolean hasPortability = false;
            IntBuffer extCount = stack.mallocInt(1);
            VK10.vkEnumerateInstanceExtensionProperties((ByteBuffer) null, extCount, null);
            org.lwjgl.vulkan.VkExtensionProperties.Buffer available =
                    org.lwjgl.vulkan.VkExtensionProperties.calloc(extCount.get(0));
            try {
                VK10.vkEnumerateInstanceExtensionProperties((ByteBuffer) null, extCount, available);
                for (int i = 0; i < extCount.get(0); i++) {
                    if (PORTABILITY_ENUM_EXT.equals(available.get(i).extensionNameString())) {
                        hasPortability = true;
                        break;
                    }
                }
            } finally {
                available.free();
            }
            if (hasPortability && !extNames.contains(PORTABILITY_ENUM_EXT)) {
                extNames.add(PORTABILITY_ENUM_EXT);
            }

            PointerBuffer ppExts = stack.mallocPointer(extNames.size());
            for (String ext : extNames) {
                ppExts.put(stack.UTF8(ext));
            }
            ppExts.flip();

            int apiVersion = VK11.VK_API_VERSION_1_1;
            IntBuffer loaderVer = stack.mallocInt(1);
            if (VK11.vkEnumerateInstanceVersion(loaderVer) == VK10.VK_SUCCESS
                    && loaderVer.get(0) >= VK12.VK_API_VERSION_1_2) {
                apiVersion = VK12.VK_API_VERSION_1_2;
            }
            VkApplicationInfo appInfo = VkApplicationInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_APPLICATION_INFO)
                    .pApplicationName(stack.UTF8("Catajomb"))
                    .applicationVersion(VK10.VK_MAKE_VERSION(0, 5, 7))
                    .pEngineName(stack.UTF8("Catajomb-Vulkan"))
                    .engineVersion(VK10.VK_MAKE_VERSION(1, 0, 0))
                    .apiVersion(apiVersion);

            VkInstanceCreateInfo createInfo = VkInstanceCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO)
                    .flags(hasPortability ? VK_INSTANCE_CREATE_ENUMERATE_PORTABILITY_BIT_KHR : 0)
                    .pApplicationInfo(appInfo)
                    .ppEnabledExtensionNames(ppExts);

            PointerBuffer pInstance = stack.mallocPointer(1);
            checkVk(VK10.vkCreateInstance(createInfo, null, pInstance), "vkCreateInstance");
            instance = new VkInstance(pInstance.get(0), createInfo);
        }
    }

    private void createSurface() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            LongBuffer pSurface = stack.mallocLong(1);
            checkVk(GLFWVulkan.glfwCreateWindowSurface(instance, windowHandle, null, pSurface),
                    "glfwCreateWindowSurface");
            surface = pSurface.get(0);
        }
    }

    private void pickPhysicalDevice() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer count = stack.mallocInt(1);
            checkVk(VK10.vkEnumeratePhysicalDevices(instance, count, null), "vkEnumeratePhysicalDevices(count)");
            if (count.get(0) == 0) {
                throw new IllegalStateException("No Vulkan physical devices found");
            }
            PointerBuffer devices = stack.mallocPointer(count.get(0));
            checkVk(VK10.vkEnumeratePhysicalDevices(instance, count, devices), "vkEnumeratePhysicalDevices");

            VkPhysicalDevice best = null;
            int bestScore = -1;
            int bestGraphics = -1;
            int bestPresent = -1;

            for (int i = 0; i < count.get(0); i++) {
                VkPhysicalDevice candidate = new VkPhysicalDevice(devices.get(i), instance);
                int[] queues = findQueueFamilies(candidate, stack);
                if (queues[0] < 0 || queues[1] < 0) {
                    continue;
                }
                if (!supportsSwapchainExtension(candidate, stack)) {
                    continue;
                }
                VkPhysicalDeviceProperties props = VkPhysicalDeviceProperties.calloc(stack);
                VK10.vkGetPhysicalDeviceProperties(candidate, props);
                int score = switch (props.deviceType()) {
                    case VK10.VK_PHYSICAL_DEVICE_TYPE_DISCRETE_GPU -> 1000;
                    case VK10.VK_PHYSICAL_DEVICE_TYPE_INTEGRATED_GPU -> 500;
                    default -> 100;
                };
                if (score > bestScore) {
                    bestScore = score;
                    best = candidate;
                    bestGraphics = queues[0];
                    bestPresent = queues[1];
                }
            }

            if (best == null) {
                throw new IllegalStateException("No suitable Vulkan GPU with swapchain support found");
            }

            physicalDevice = best;
            graphicsQueueFamily = bestGraphics;
            presentQueueFamily = bestPresent;

            VkPhysicalDeviceProperties props = VkPhysicalDeviceProperties.calloc(stack);
            VK10.vkGetPhysicalDeviceProperties(physicalDevice, props);
            int api = props.apiVersion();
            graphicsApiVersion = "Vulkan "
                    + VK10.VK_VERSION_MAJOR(api) + "."
                    + VK10.VK_VERSION_MINOR(api) + "."
                    + VK10.VK_VERSION_PATCH(api);
            graphicsAdapterVendor = decodeVendorId(props.vendorID());
            graphicsAdapterModel = props.deviceNameString();
            maxTextureSize = Math.max(1024, props.limits().maxImageDimension2D());
            depthFormat = findDepthFormat(stack);
            rayTracingSupported = checkRayTracingSupport(physicalDevice, api, stack);
            Logging.getInstance().addLogMessage(
                    "Hardware ray tracing (VK_KHR_ray_query): "
                            + (rayTracingSupported ? "SUPPORTED" : "NOT SUPPORTED"));
        }
    }

    private boolean checkRayTracingSupport(VkPhysicalDevice dev, int apiVersion, MemoryStack stack) {
        if (apiVersion < VK12.VK_API_VERSION_1_2) {
            return false;
        }
        if (!supportsDeviceExtensions(dev, new String[] {
                KHRAccelerationStructure.VK_KHR_ACCELERATION_STRUCTURE_EXTENSION_NAME,
                KHRRayQuery.VK_KHR_RAY_QUERY_EXTENSION_NAME,
                KHRDeferredHostOperations.VK_KHR_DEFERRED_HOST_OPERATIONS_EXTENSION_NAME
        })) {
            return false;
        }
        VkPhysicalDeviceRayQueryFeaturesKHR rqFeatures = VkPhysicalDeviceRayQueryFeaturesKHR.calloc(stack)
                .sType(KHRRayQuery.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_RAY_QUERY_FEATURES_KHR);
        VkPhysicalDeviceAccelerationStructureFeaturesKHR asFeatures =
                VkPhysicalDeviceAccelerationStructureFeaturesKHR.calloc(stack)
                        .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_ACCELERATION_STRUCTURE_FEATURES_KHR)
                        .pNext(rqFeatures.address());
        VkPhysicalDeviceVulkan12Features vk12Features = VkPhysicalDeviceVulkan12Features.calloc(stack)
                .sType(VK12.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VULKAN_1_2_FEATURES)
                .pNext(asFeatures.address());
        VkPhysicalDeviceFeatures2 features2 = VkPhysicalDeviceFeatures2.calloc(stack)
                .sType(VK11.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_FEATURES_2)
                .pNext(vk12Features.address());
        VK11.vkGetPhysicalDeviceFeatures2(dev, features2);
        return vk12Features.bufferDeviceAddress()
                && asFeatures.accelerationStructure()
                && rqFeatures.rayQuery();
    }

    private boolean supportsDeviceExtensions(VkPhysicalDevice dev, String[] required) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer count = stack.mallocInt(1);
            VK10.vkEnumerateDeviceExtensionProperties(dev, (ByteBuffer) null, count, null);
            org.lwjgl.vulkan.VkExtensionProperties.Buffer exts =
                    org.lwjgl.vulkan.VkExtensionProperties.calloc(count.get(0));
            try {
                VK10.vkEnumerateDeviceExtensionProperties(dev, (ByteBuffer) null, count, exts);
                for (String req : required) {
                    boolean found = false;
                    for (int i = 0; i < count.get(0); i++) {
                        if (req.equals(exts.get(i).extensionNameString())) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        return false;
                    }
                }
                return true;
            } finally {
                exts.free();
            }
        }
    }

    private static String decodeVendorId(int vendorId) {
        return switch (vendorId) {
            case 0x1002 -> "AMD";
            case 0x10DE -> "NVIDIA";
            case 0x8086 -> "Intel";
            case 0x106B -> "Apple";
            case 0x13B5 -> "ARM";
            default -> "0x" + Integer.toHexString(vendorId);
        };
    }

    private int[] findQueueFamilies(VkPhysicalDevice dev, MemoryStack stack) {
        IntBuffer count = stack.mallocInt(1);
        VK10.vkGetPhysicalDeviceQueueFamilyProperties(dev, count, null);
        VkQueueFamilyProperties.Buffer props = VkQueueFamilyProperties.calloc(count.get(0), stack);
        VK10.vkGetPhysicalDeviceQueueFamilyProperties(dev, count, props);
        int graphics = -1;
        int present = -1;
        IntBuffer supported = stack.mallocInt(1);
        for (int i = 0; i < count.get(0); i++) {
            if ((props.get(i).queueFlags() & VK10.VK_QUEUE_GRAPHICS_BIT) != 0 && graphics < 0) {
                graphics = i;
            }
            KHRSurface.vkGetPhysicalDeviceSurfaceSupportKHR(dev, i, surface, supported);
            if (supported.get(0) == VK10.VK_TRUE && present < 0) {
                present = i;
            }
        }
        return new int[] { graphics, present };
    }

    private boolean supportsSwapchainExtension(VkPhysicalDevice dev, MemoryStack stack) {
        IntBuffer count = stack.mallocInt(1);
        VK10.vkEnumerateDeviceExtensionProperties(dev, (ByteBuffer) null, count, null);
        org.lwjgl.vulkan.VkExtensionProperties.Buffer exts =
                org.lwjgl.vulkan.VkExtensionProperties.calloc(count.get(0));
        try {
            VK10.vkEnumerateDeviceExtensionProperties(dev, (ByteBuffer) null, count, exts);
            for (int i = 0; i < count.get(0); i++) {
                if (KHRSwapchain.VK_KHR_SWAPCHAIN_EXTENSION_NAME.equals(exts.get(i).extensionNameString())) {
                    return true;
                }
            }
        } finally {
            exts.free();
        }
        return false;
    }

    private int findDepthFormat(MemoryStack stack) {
        int[] candidates = {
                VK10.VK_FORMAT_D32_SFLOAT,
                VK10.VK_FORMAT_D32_SFLOAT_S8_UINT,
                VK10.VK_FORMAT_D24_UNORM_S8_UINT,
                VK10.VK_FORMAT_D16_UNORM
        };
        org.lwjgl.vulkan.VkFormatProperties props = org.lwjgl.vulkan.VkFormatProperties.calloc(stack);
        for (int fmt : candidates) {
            VK10.vkGetPhysicalDeviceFormatProperties(physicalDevice, fmt, props);
            if ((props.optimalTilingFeatures() & VK10.VK_FORMAT_FEATURE_DEPTH_STENCIL_ATTACHMENT_BIT) != 0) {
                return fmt;
            }
        }
        return VK10.VK_FORMAT_D32_SFLOAT;
    }

    private void createLogicalDevice() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            int[] uniqueFamilies = (graphicsQueueFamily == presentQueueFamily)
                    ? new int[] { graphicsQueueFamily }
                    : new int[] { graphicsQueueFamily, presentQueueFamily };

            VkDeviceQueueCreateInfo.Buffer queueInfos =
                    VkDeviceQueueCreateInfo.calloc(uniqueFamilies.length, stack);
            for (int i = 0; i < uniqueFamilies.length; i++) {
                queueInfos.get(i)
                        .sType(VK10.VK_STRUCTURE_TYPE_DEVICE_QUEUE_CREATE_INFO)
                        .queueFamilyIndex(uniqueFamilies[i])
                        .pQueuePriorities(stack.floats(1.0f));
            }

            PointerBuffer ppExts;
            VkDeviceCreateInfo createInfo = VkDeviceCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DEVICE_CREATE_INFO)
                    .pQueueCreateInfos(queueInfos);

            if (rayTracingSupported) {
                ppExts = stack.pointers(
                        stack.UTF8(KHRSwapchain.VK_KHR_SWAPCHAIN_EXTENSION_NAME),
                        stack.UTF8(KHRAccelerationStructure.VK_KHR_ACCELERATION_STRUCTURE_EXTENSION_NAME),
                        stack.UTF8(KHRRayQuery.VK_KHR_RAY_QUERY_EXTENSION_NAME),
                        stack.UTF8(KHRDeferredHostOperations.VK_KHR_DEFERRED_HOST_OPERATIONS_EXTENSION_NAME));
                VkPhysicalDeviceRayQueryFeaturesKHR rqFeatures = VkPhysicalDeviceRayQueryFeaturesKHR.calloc(stack)
                        .sType(KHRRayQuery.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_RAY_QUERY_FEATURES_KHR)
                        .rayQuery(true);
                VkPhysicalDeviceAccelerationStructureFeaturesKHR asFeatures =
                        VkPhysicalDeviceAccelerationStructureFeaturesKHR.calloc(stack)
                                .sType(KHRAccelerationStructure.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_ACCELERATION_STRUCTURE_FEATURES_KHR)
                                .accelerationStructure(true)
                                .pNext(rqFeatures.address());
                VkPhysicalDeviceVulkan12Features vk12Features = VkPhysicalDeviceVulkan12Features.calloc(stack)
                        .sType(VK12.VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VULKAN_1_2_FEATURES)
                        .bufferDeviceAddress(true)
                        .pNext(asFeatures.address());
                createInfo.pNext(vk12Features.address());
            } else {
                ppExts = stack.pointers(stack.UTF8(KHRSwapchain.VK_KHR_SWAPCHAIN_EXTENSION_NAME));
            }
            createInfo.ppEnabledExtensionNames(ppExts);

            PointerBuffer pDevice = stack.mallocPointer(1);
            checkVk(VK10.vkCreateDevice(physicalDevice, createInfo, null, pDevice), "vkCreateDevice");
            device = new VkDevice(pDevice.get(0), physicalDevice, createInfo);

            PointerBuffer pQueue = stack.mallocPointer(1);
            VK10.vkGetDeviceQueue(device, graphicsQueueFamily, 0, pQueue);
            graphicsQueue = new VkQueue(pQueue.get(0), device);
            VK10.vkGetDeviceQueue(device, presentQueueFamily, 0, pQueue);
            presentQueue = new VkQueue(pQueue.get(0), device);
        }
    }

    private void createCommandPool() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkCommandPoolCreateInfo poolInfo = VkCommandPoolCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_POOL_CREATE_INFO)
                    .flags(VK10.VK_COMMAND_POOL_CREATE_RESET_COMMAND_BUFFER_BIT)
                    .queueFamilyIndex(graphicsQueueFamily);
            LongBuffer pPool = stack.mallocLong(1);
            checkVk(VK10.vkCreateCommandPool(device, poolInfo, null, pPool), "vkCreateCommandPool");
            commandPool = pPool.get(0);
        }
    }

    private void createSamplers() {
        samplerNearest = createSampler(VK10.VK_FILTER_NEAREST);
        samplerLinear = createSampler(VK10.VK_FILTER_LINEAR);
    }

    private long createSampler(int filter) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkSamplerCreateInfo info = VkSamplerCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SAMPLER_CREATE_INFO)
                    .magFilter(filter)
                    .minFilter(filter)
                    .mipmapMode(VK10.VK_SAMPLER_MIPMAP_MODE_NEAREST)
                    .addressModeU(VK10.VK_SAMPLER_ADDRESS_MODE_CLAMP_TO_EDGE)
                    .addressModeV(VK10.VK_SAMPLER_ADDRESS_MODE_CLAMP_TO_EDGE)
                    .addressModeW(VK10.VK_SAMPLER_ADDRESS_MODE_CLAMP_TO_EDGE)
                    .anisotropyEnable(false)
                    .maxAnisotropy(1.0f)
                    .borderColor(VK10.VK_BORDER_COLOR_INT_OPAQUE_BLACK)
                    .unnormalizedCoordinates(false)
                    .compareEnable(false)
                    .minLod(0.0f)
                    .maxLod(0.0f);
            LongBuffer pSampler = stack.mallocLong(1);
            checkVk(VK10.vkCreateSampler(device, info, null, pSampler), "vkCreateSampler");
            return pSampler.get(0);
        }
    }

    private void createDescriptorLayoutAndPool() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkDescriptorSetLayoutBinding.Buffer binding = VkDescriptorSetLayoutBinding.calloc(1, stack)
                    .binding(0)
                    .descriptorType(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .descriptorCount(1)
                    .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT);
            VkDescriptorSetLayoutCreateInfo layoutInfo = VkDescriptorSetLayoutCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_LAYOUT_CREATE_INFO)
                    .pBindings(binding);
            LongBuffer pLayout = stack.mallocLong(1);
            checkVk(VK10.vkCreateDescriptorSetLayout(device, layoutInfo, null, pLayout), "vkCreateDescriptorSetLayout");
            descriptorSetLayout = pLayout.get(0);

            VkDescriptorPoolSize.Buffer poolSize = VkDescriptorPoolSize.calloc(1, stack)
                    .type(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .descriptorCount(4096);
            VkDescriptorPoolCreateInfo poolInfo = VkDescriptorPoolCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_POOL_CREATE_INFO)
                    .flags(VK10.VK_DESCRIPTOR_POOL_CREATE_FREE_DESCRIPTOR_SET_BIT)
                    .pPoolSizes(poolSize)
                    .maxSets(4096);
            LongBuffer pPool = stack.mallocLong(1);
            checkVk(VK10.vkCreateDescriptorPool(device, poolInfo, null, pPool), "vkCreateDescriptorPool");
            descriptorPool = pPool.get(0);

            VkPushConstantRange.Buffer pushRange = VkPushConstantRange.calloc(1, stack)
                    .stageFlags(VK10.VK_SHADER_STAGE_VERTEX_BIT)
                    .offset(0)
                    .size(64);
            VkPipelineLayoutCreateInfo pipelineLayoutInfo = VkPipelineLayoutCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO)
                    .pSetLayouts(stack.longs(descriptorSetLayout))
                    .pPushConstantRanges(pushRange);
            LongBuffer pPipelineLayout = stack.mallocLong(1);
            checkVk(VK10.vkCreatePipelineLayout(device, pipelineLayoutInfo, null, pPipelineLayout),
                    "vkCreatePipelineLayout");
            pipelineLayout = pPipelineLayout.get(0);
        }
    }

    private void loadShaders() {
        byte[] vertCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb.vert.spv");
        byte[] fragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb.frag.spv");
        vertShaderModule = VulkanShaderLoader.createShaderModule(device, vertCode);
        fragShaderModule = VulkanShaderLoader.createShaderModule(device, fragCode);
        if (rayTracingSupported) {
            byte[] rtVertCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_rt.vert.spv");
            byte[] rtFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_rt.frag.spv");
            rtVertShaderModule = VulkanShaderLoader.createShaderModule(device, rtVertCode);
            rtFragShaderModule = VulkanShaderLoader.createShaderModule(device, rtFragCode);
        }
    }

    private void createSwapchainObjects() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkSurfaceCapabilitiesKHR caps = VkSurfaceCapabilitiesKHR.calloc(stack);
            checkVk(KHRSurface.vkGetPhysicalDeviceSurfaceCapabilitiesKHR(physicalDevice, surface, caps),
                    "vkGetPhysicalDeviceSurfaceCapabilitiesKHR");

            swapchainWidth = Math.max(caps.minImageExtent().width(),
                    Math.min(caps.maxImageExtent().width(), Math.max(1, windowWidth)));
            swapchainHeight = Math.max(caps.minImageExtent().height(),
                    Math.min(caps.maxImageExtent().height(), Math.max(1, windowHeight)));
            if (caps.currentExtent().width() != 0xFFFFFFFF && caps.currentExtent().width() > 0) {
                swapchainWidth = caps.currentExtent().width();
                swapchainHeight = caps.currentExtent().height();
            }

            IntBuffer formatCount = stack.mallocInt(1);
            KHRSurface.vkGetPhysicalDeviceSurfaceFormatsKHR(physicalDevice, surface, formatCount, null);
            VkSurfaceFormatKHR.Buffer formats = VkSurfaceFormatKHR.calloc(formatCount.get(0), stack);
            KHRSurface.vkGetPhysicalDeviceSurfaceFormatsKHR(physicalDevice, surface, formatCount, formats);
            VkSurfaceFormatKHR chosenFormat = formats.get(0);
            for (int i = 0; i < formatCount.get(0); i++) {
                VkSurfaceFormatKHR f = formats.get(i);
                if (f.format() == VK10.VK_FORMAT_B8G8R8A8_UNORM
                        && f.colorSpace() == KHRSurface.VK_COLOR_SPACE_SRGB_NONLINEAR_KHR) {
                    chosenFormat = f;
                    break;
                }
            }
            swapchainImageFormat = chosenFormat.format();

            IntBuffer presentCount = stack.mallocInt(1);
            KHRSurface.vkGetPhysicalDeviceSurfacePresentModesKHR(physicalDevice, surface, presentCount, null);
            IntBuffer presentModes = stack.mallocInt(presentCount.get(0));
            KHRSurface.vkGetPhysicalDeviceSurfacePresentModesKHR(physicalDevice, surface, presentCount, presentModes);
            int chosenPresentMode = KHRSurface.VK_PRESENT_MODE_FIFO_KHR;
            if (!currentVSync) {
                for (int i = 0; i < presentCount.get(0); i++) {
                    if (presentModes.get(i) == KHRSurface.VK_PRESENT_MODE_IMMEDIATE_KHR) {
                        chosenPresentMode = KHRSurface.VK_PRESENT_MODE_IMMEDIATE_KHR;
                        break;
                    }
                    if (presentModes.get(i) == KHRSurface.VK_PRESENT_MODE_MAILBOX_KHR) {
                        chosenPresentMode = KHRSurface.VK_PRESENT_MODE_MAILBOX_KHR;
                    }
                }
            }

            int imageCount = caps.minImageCount() + 1;
            if (caps.maxImageCount() > 0 && imageCount > caps.maxImageCount()) {
                imageCount = caps.maxImageCount();
            }

            swapchainSupportsTransferSrc = (caps.supportedUsageFlags() & VK10.VK_IMAGE_USAGE_TRANSFER_SRC_BIT) != 0;
            int usage = VK10.VK_IMAGE_USAGE_COLOR_ATTACHMENT_BIT
                    | (swapchainSupportsTransferSrc ? VK10.VK_IMAGE_USAGE_TRANSFER_SRC_BIT : 0);

            VkSwapchainCreateInfoKHR scInfo = VkSwapchainCreateInfoKHR.calloc(stack)
                    .sType(KHRSwapchain.VK_STRUCTURE_TYPE_SWAPCHAIN_CREATE_INFO_KHR)
                    .surface(surface)
                    .minImageCount(imageCount)
                    .imageFormat(chosenFormat.format())
                    .imageColorSpace(chosenFormat.colorSpace())
                    .imageArrayLayers(1)
                    .imageUsage(usage)
                    .preTransform(caps.currentTransform())
                    .compositeAlpha(KHRSurface.VK_COMPOSITE_ALPHA_OPAQUE_BIT_KHR)
                    .presentMode(chosenPresentMode)
                    .clipped(true)
                    .oldSwapchain(VK10.VK_NULL_HANDLE);
            scInfo.imageExtent().set(swapchainWidth, swapchainHeight);

            if (graphicsQueueFamily != presentQueueFamily) {
                scInfo.imageSharingMode(VK10.VK_SHARING_MODE_CONCURRENT)
                        .pQueueFamilyIndices(stack.ints(graphicsQueueFamily, presentQueueFamily));
            } else {
                scInfo.imageSharingMode(VK10.VK_SHARING_MODE_EXCLUSIVE);
            }

            LongBuffer pSwapchain = stack.mallocLong(1);
            checkVk(KHRSwapchain.vkCreateSwapchainKHR(device, scInfo, null, pSwapchain), "vkCreateSwapchainKHR");
            swapchain = pSwapchain.get(0);

            IntBuffer scImgCount = stack.mallocInt(1);
            KHRSwapchain.vkGetSwapchainImagesKHR(device, swapchain, scImgCount, null);
            LongBuffer scImages = stack.mallocLong(scImgCount.get(0));
            KHRSwapchain.vkGetSwapchainImagesKHR(device, swapchain, scImgCount, scImages);
            swapchainImages = new long[scImgCount.get(0)];
            swapchainImageViews = new long[scImgCount.get(0)];
            renderFinishedSemaphores = new long[scImgCount.get(0)];
            for (int i = 0; i < swapchainImages.length; i++) {
                swapchainImages[i] = scImages.get(i);
                swapchainImageViews[i] = createImageView(
                        swapchainImages[i], swapchainImageFormat, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
                renderFinishedSemaphores[i] = createSemaphore();
            }
        }

        long[] dImg = new long[1];
        long[] dMem = new long[1];
        createImage(swapchainWidth, swapchainHeight,
                depthFormat,
                VK10.VK_IMAGE_TILING_OPTIMAL,
                VK10.VK_IMAGE_USAGE_DEPTH_STENCIL_ATTACHMENT_BIT,
                VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT,
                dImg, dMem);
        depthImage = dImg[0];
        depthMemory = dMem[0];
        depthImageView = createImageView(depthImage, depthFormat, VK10.VK_IMAGE_ASPECT_DEPTH_BIT);

        mainRenderPass = createRenderPass(swapchainImageFormat, KHRSwapchain.VK_IMAGE_LAYOUT_PRESENT_SRC_KHR);
        pipeline2DBlend = createPipeline(mainRenderPass, false, false, true, VK10.VK_CULL_MODE_NONE);
        pipeline3DWallCull = createPipeline(mainRenderPass, true, true, false, VK10.VK_CULL_MODE_BACK_BIT);
        pipeline3DTileNoWrite = createPipeline(mainRenderPass, true, false, false, VK10.VK_CULL_MODE_NONE);
        pipeline3DSpriteBlend = createPipeline(mainRenderPass, true, false, true, VK10.VK_CULL_MODE_NONE);
        pipeline3DSolidNoCull = createPipeline(mainRenderPass, true, true, false, VK10.VK_CULL_MODE_NONE);
        pipeline3DAdditive = createPipeline(mainRenderPass, vertShaderModule, fragShaderModule, pipelineLayout,
                true, false, true, true, VK10.VK_CULL_MODE_NONE);
        pipeline2DAdditive = createPipeline(mainRenderPass, vertShaderModule, fragShaderModule, pipelineLayout,
                false, false, true, true, VK10.VK_CULL_MODE_NONE);
        if (rayTracingSupported && vulkanRayTracing != null) {
            long rtLayout = vulkanRayTracing.getPipelineLayout();
            rtPipeline3DWallCull = createPipeline(mainRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, true, false, VK10.VK_CULL_MODE_BACK_BIT);
            rtPipeline3DTileNoWrite = createPipeline(mainRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, false, false, VK10.VK_CULL_MODE_NONE);
            rtPipeline3DSpriteBlend = createPipeline(mainRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, false, true, VK10.VK_CULL_MODE_NONE);
        }
        if (rayTracingSupported && vulkanPathTracing != null) {
            vulkanPathTracing.recreateMainDisplayPipeline(mainRenderPass);
        }

        swapchainFramebuffers = new long[swapchainImageViews.length];
        for (int i = 0; i < swapchainImageViews.length; i++) {
            swapchainFramebuffers[i] = createFramebuffer(
                    mainRenderPass, swapchainImageViews[i], depthImageView, swapchainWidth, swapchainHeight);
        }
        lastPresentedImageIndex = -1;
    }

    private void recreateSwapchain() {
        VK10.vkDeviceWaitIdle(device);
        destroySwapchainObjects();
        if (windowWidth <= 0 || windowHeight <= 0) {
            return;
        }
        createSwapchainObjects();
    }

    private void destroySwapchainObjects() {
        if (device == null) {
            return;
        }
        for (long fb : swapchainFramebuffers) {
            if (fb != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyFramebuffer(device, fb, null);
            }
        }
        swapchainFramebuffers = new long[0];

        destroyPipeline(pipeline2DBlend);
        pipeline2DBlend = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline3DWallCull);
        pipeline3DWallCull = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline3DTileNoWrite);
        pipeline3DTileNoWrite = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline3DSpriteBlend);
        pipeline3DSpriteBlend = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline3DSolidNoCull);
        pipeline3DSolidNoCull = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline3DAdditive);
        pipeline3DAdditive = VK10.VK_NULL_HANDLE;
        destroyPipeline(pipeline2DAdditive);
        pipeline2DAdditive = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtPipeline3DWallCull);
        rtPipeline3DWallCull = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtPipeline3DTileNoWrite);
        rtPipeline3DTileNoWrite = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtPipeline3DSpriteBlend);
        rtPipeline3DSpriteBlend = VK10.VK_NULL_HANDLE;
        if (vulkanPathTracing != null) {
            vulkanPathTracing.destroyMainDisplayPipeline();
        }

        if (mainRenderPass != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyRenderPass(device, mainRenderPass, null);
            mainRenderPass = VK10.VK_NULL_HANDLE;
        }

        if (depthImageView != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImageView(device, depthImageView, null);
            depthImageView = VK10.VK_NULL_HANDLE;
        }
        if (depthImage != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImage(device, depthImage, null);
            depthImage = VK10.VK_NULL_HANDLE;
        }
        if (depthMemory != VK10.VK_NULL_HANDLE) {
            VK10.vkFreeMemory(device, depthMemory, null);
            depthMemory = VK10.VK_NULL_HANDLE;
        }

        for (long sem : renderFinishedSemaphores) {
            if (sem != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroySemaphore(device, sem, null);
            }
        }
        renderFinishedSemaphores = new long[0];

        for (long view : swapchainImageViews) {
            if (view != VK10.VK_NULL_HANDLE) {
                VK10.vkDestroyImageView(device, view, null);
            }
        }
        swapchainImageViews = new long[0];
        swapchainImages = new long[0];

        if (swapchain != VK10.VK_NULL_HANDLE) {
            KHRSwapchain.vkDestroySwapchainKHR(device, swapchain, null);
            swapchain = VK10.VK_NULL_HANDLE;
        }
    }

    private void createOffscreenRenderPassAndPipelines() {
        offscreenRenderPass = createRenderPass(
                VK10.VK_FORMAT_R8G8B8A8_UNORM, VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL);
        offscreenWallCull = createPipeline(offscreenRenderPass, true, true, false, VK10.VK_CULL_MODE_BACK_BIT);
        offscreenTileNoWrite = createPipeline(offscreenRenderPass, true, false, false, VK10.VK_CULL_MODE_NONE);
        offscreenSpriteBlend = createPipeline(offscreenRenderPass, true, false, true, VK10.VK_CULL_MODE_NONE);
        offscreen3DAdditive = createPipeline(offscreenRenderPass, vertShaderModule, fragShaderModule, pipelineLayout,
                true, false, true, true, VK10.VK_CULL_MODE_NONE);
        offscreen2DAdditive = createPipeline(offscreenRenderPass, vertShaderModule, fragShaderModule, pipelineLayout,
                false, false, true, true, VK10.VK_CULL_MODE_NONE);
        if (rayTracingSupported && vulkanRayTracing != null) {
            long rtLayout = vulkanRayTracing.getPipelineLayout();
            rtOffscreenWallCull = createPipeline(offscreenRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, true, false, VK10.VK_CULL_MODE_BACK_BIT);
            rtOffscreenTileNoWrite = createPipeline(offscreenRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, false, false, VK10.VK_CULL_MODE_NONE);
            rtOffscreenSpriteBlend = createPipeline(offscreenRenderPass, rtVertShaderModule, rtFragShaderModule,
                    rtLayout, true, false, true, VK10.VK_CULL_MODE_NONE);
        }
        if (rayTracingSupported && vulkanPathTracing != null) {
            vulkanPathTracing.createOffscreenDisplayPipeline(offscreenRenderPass);
        }
    }

    private void destroyOffscreenPipelines() {
        destroyPipeline(offscreenWallCull);
        offscreenWallCull = VK10.VK_NULL_HANDLE;
        destroyPipeline(offscreenTileNoWrite);
        offscreenTileNoWrite = VK10.VK_NULL_HANDLE;
        destroyPipeline(offscreenSpriteBlend);
        offscreenSpriteBlend = VK10.VK_NULL_HANDLE;
        destroyPipeline(offscreen3DAdditive);
        offscreen3DAdditive = VK10.VK_NULL_HANDLE;
        destroyPipeline(offscreen2DAdditive);
        offscreen2DAdditive = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtOffscreenWallCull);
        rtOffscreenWallCull = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtOffscreenTileNoWrite);
        rtOffscreenTileNoWrite = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtOffscreenSpriteBlend);
        rtOffscreenSpriteBlend = VK10.VK_NULL_HANDLE;
        if (vulkanPathTracing != null) {
            vulkanPathTracing.destroyOffscreenDisplayPipeline();
        }
        if (device != null && offscreenRenderPass != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyRenderPass(device, offscreenRenderPass, null);
            offscreenRenderPass = VK10.VK_NULL_HANDLE;
        }
    }

    private void ensureOffscreenTarget(int width, int height) {
        if (offscreenTarget != null && offscreenTarget.width == width && offscreenTarget.height == height) {
            return;
        }
        if (offscreenTarget != null) {
            VK10.vkDeviceWaitIdle(device);
            destroyOffscreenTarget();
        }
        OffscreenTarget t = new OffscreenTarget();
        t.width = width;
        t.height = height;

        long[] cImg = new long[1];
        long[] cMem = new long[1];
        createImage(width, height,
                VK10.VK_FORMAT_R8G8B8A8_UNORM,
                VK10.VK_IMAGE_TILING_OPTIMAL,
                VK10.VK_IMAGE_USAGE_COLOR_ATTACHMENT_BIT | VK10.VK_IMAGE_USAGE_SAMPLED_BIT,
                VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT,
                cImg, cMem);
        t.colorImage = cImg[0];
        t.colorMemory = cMem[0];
        t.colorView = createImageView(t.colorImage, VK10.VK_FORMAT_R8G8B8A8_UNORM, VK10.VK_IMAGE_ASPECT_COLOR_BIT);

        long[] dImg = new long[1];
        long[] dMem = new long[1];
        createImage(width, height,
                depthFormat,
                VK10.VK_IMAGE_TILING_OPTIMAL,
                VK10.VK_IMAGE_USAGE_DEPTH_STENCIL_ATTACHMENT_BIT,
                VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT,
                dImg, dMem);
        t.depthImage = dImg[0];
        t.depthMemory = dMem[0];
        t.depthView = createImageView(t.depthImage, depthFormat, VK10.VK_IMAGE_ASPECT_DEPTH_BIT);

        t.framebuffer = createFramebuffer(offscreenRenderPass, t.colorView, t.depthView, width, height);
        t.descriptorSetNearest = allocateAndUpdateDescriptorSet(t.colorView, samplerNearest);
        t.descriptorSetLinear = allocateAndUpdateDescriptorSet(t.colorView, samplerLinear);
        offscreenTarget = t;
    }

    private void destroyOffscreenTarget() {
        if (device == null || offscreenTarget == null) {
            return;
        }
        OffscreenTarget t = offscreenTarget;
        offscreenTarget = null;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VK10.vkFreeDescriptorSets(device, descriptorPool, stack.longs(t.descriptorSetNearest));
            VK10.vkFreeDescriptorSets(device, descriptorPool, stack.longs(t.descriptorSetLinear));
        }
        VK10.vkDestroyFramebuffer(device, t.framebuffer, null);
        VK10.vkDestroyImageView(device, t.colorView, null);
        VK10.vkDestroyImage(device, t.colorImage, null);
        VK10.vkFreeMemory(device, t.colorMemory, null);
        VK10.vkDestroyImageView(device, t.depthView, null);
        VK10.vkDestroyImage(device, t.depthImage, null);
        VK10.vkFreeMemory(device, t.depthMemory, null);
    }

    private void destroyPipeline(long pipeline) {
        if (device != null && pipeline != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipeline(device, pipeline, null);
        }
    }

    private long createRenderPass(int colorFormat, int finalColorLayout) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkAttachmentDescription.Buffer attachments = VkAttachmentDescription.calloc(2, stack);
            attachments.get(0)
                    .format(colorFormat)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_CLEAR)
                    .storeOp(VK10.VK_ATTACHMENT_STORE_OP_STORE)
                    .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                    .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .finalLayout(finalColorLayout);
            attachments.get(1)
                    .format(depthFormat)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_CLEAR)
                    .storeOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                    .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .finalLayout(VK10.VK_IMAGE_LAYOUT_DEPTH_STENCIL_ATTACHMENT_OPTIMAL);

            VkAttachmentReference.Buffer colorRef = VkAttachmentReference.calloc(1, stack)
                    .attachment(0)
                    .layout(VK10.VK_IMAGE_LAYOUT_COLOR_ATTACHMENT_OPTIMAL);
            VkAttachmentReference depthRef = VkAttachmentReference.calloc(stack)
                    .attachment(1)
                    .layout(VK10.VK_IMAGE_LAYOUT_DEPTH_STENCIL_ATTACHMENT_OPTIMAL);

            VkSubpassDescription.Buffer subpass = VkSubpassDescription.calloc(1, stack)
                    .pipelineBindPoint(VK10.VK_PIPELINE_BIND_POINT_GRAPHICS)
                    .colorAttachmentCount(1)
                    .pColorAttachments(colorRef)
                    .pDepthStencilAttachment(depthRef);

            VkSubpassDependency.Buffer dependency = VkSubpassDependency.calloc(1, stack)
                    .srcSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .dstSubpass(0)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT
                            | VK10.VK_PIPELINE_STAGE_EARLY_FRAGMENT_TESTS_BIT)
                    .srcAccessMask(0)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT
                            | VK10.VK_PIPELINE_STAGE_EARLY_FRAGMENT_TESTS_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT
                            | VK10.VK_ACCESS_DEPTH_STENCIL_ATTACHMENT_WRITE_BIT);

            VkRenderPassCreateInfo rpInfo = VkRenderPassCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_CREATE_INFO)
                    .pAttachments(attachments)
                    .pSubpasses(subpass)
                    .pDependencies(dependency);
            LongBuffer pRp = stack.mallocLong(1);
            checkVk(VK10.vkCreateRenderPass(device, rpInfo, null, pRp), "vkCreateRenderPass");
            return pRp.get(0);
        }
    }

    private long createPipeline(
            long renderPass, boolean depthTest, boolean depthWrite, boolean blend, int cullMode) {
        return createPipeline(renderPass, vertShaderModule, fragShaderModule, pipelineLayout,
                depthTest, depthWrite, blend, false, cullMode);
    }

    private long createPipeline(
            long renderPass, long vertModule, long fragModule, long activePipelineLayout,
            boolean depthTest, boolean depthWrite, boolean blend, int cullMode) {
        return createPipeline(renderPass, vertModule, fragModule, activePipelineLayout,
                depthTest, depthWrite, blend, false, cullMode);
    }

    private long createPipeline(
            long renderPass, long vertModule, long fragModule, long activePipelineLayout,
            boolean depthTest, boolean depthWrite, boolean blend, boolean additiveBlend, int cullMode) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPipelineShaderStageCreateInfo.Buffer stages = VkPipelineShaderStageCreateInfo.calloc(2, stack);
            stages.get(0)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_CREATE_INFO)
                    .stage(VK10.VK_SHADER_STAGE_VERTEX_BIT)
                    .module(vertModule)
                    .pName(stack.UTF8("main"));
            stages.get(1)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_CREATE_INFO)
                    .stage(VK10.VK_SHADER_STAGE_FRAGMENT_BIT)
                    .module(fragModule)
                    .pName(stack.UTF8("main"));

            VkVertexInputBindingDescription.Buffer binding = VkVertexInputBindingDescription.calloc(1, stack)
                    .binding(0)
                    .stride(VERTEX_STRIDE)
                    .inputRate(VK10.VK_VERTEX_INPUT_RATE_VERTEX);
            VkVertexInputAttributeDescription.Buffer attrs = VkVertexInputAttributeDescription.calloc(3, stack);
            attrs.get(0).binding(0).location(0).format(VK10.VK_FORMAT_R32G32B32_SFLOAT).offset(0);
            attrs.get(1).binding(0).location(1).format(VK10.VK_FORMAT_R32G32_SFLOAT).offset(12);
            attrs.get(2).binding(0).location(2).format(VK10.VK_FORMAT_R32G32B32A32_SFLOAT).offset(20);

            VkPipelineVertexInputStateCreateInfo vertexInput = VkPipelineVertexInputStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VERTEX_INPUT_STATE_CREATE_INFO)
                    .pVertexBindingDescriptions(binding)
                    .pVertexAttributeDescriptions(attrs);

            VkPipelineInputAssemblyStateCreateInfo inputAssembly = VkPipelineInputAssemblyStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_INPUT_ASSEMBLY_STATE_CREATE_INFO)
                    .topology(VK10.VK_PRIMITIVE_TOPOLOGY_TRIANGLE_LIST)
                    .primitiveRestartEnable(false);

            VkPipelineViewportStateCreateInfo viewportState = VkPipelineViewportStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VIEWPORT_STATE_CREATE_INFO)
                    .viewportCount(1)
                    .scissorCount(1);

            VkPipelineRasterizationStateCreateInfo raster = VkPipelineRasterizationStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_RASTERIZATION_STATE_CREATE_INFO)
                    .depthClampEnable(false)
                    .rasterizerDiscardEnable(false)
                    .polygonMode(VK10.VK_POLYGON_MODE_FILL)
                    .lineWidth(1.0f)
                    .cullMode(cullMode)
                    .frontFace(VK10.VK_FRONT_FACE_CLOCKWISE)
                    .depthBiasEnable(false);

            VkPipelineMultisampleStateCreateInfo multisample = VkPipelineMultisampleStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_MULTISAMPLE_STATE_CREATE_INFO)
                    .sampleShadingEnable(false)
                    .rasterizationSamples(VK10.VK_SAMPLE_COUNT_1_BIT);

            VkPipelineDepthStencilStateCreateInfo depthStencil = VkPipelineDepthStencilStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_DEPTH_STENCIL_STATE_CREATE_INFO)
                    .depthTestEnable(depthTest)
                    .depthWriteEnable(depthWrite)
                    .depthCompareOp(VK10.VK_COMPARE_OP_LESS_OR_EQUAL)
                    .depthBoundsTestEnable(false)
                    .stencilTestEnable(false);

            VkPipelineColorBlendAttachmentState.Buffer blendAtt =
                    VkPipelineColorBlendAttachmentState.calloc(1, stack)
                            .colorWriteMask(VK10.VK_COLOR_COMPONENT_R_BIT
                                    | VK10.VK_COLOR_COMPONENT_G_BIT
                                    | VK10.VK_COLOR_COMPONENT_B_BIT
                                    | VK10.VK_COLOR_COMPONENT_A_BIT)
                            .blendEnable(blend)
                            .srcColorBlendFactor(VK10.VK_BLEND_FACTOR_SRC_ALPHA)
                            .dstColorBlendFactor(additiveBlend
                                    ? VK10.VK_BLEND_FACTOR_ONE
                                    : VK10.VK_BLEND_FACTOR_ONE_MINUS_SRC_ALPHA)
                            .colorBlendOp(VK10.VK_BLEND_OP_ADD)
                            .srcAlphaBlendFactor(additiveBlend
                                    ? VK10.VK_BLEND_FACTOR_ZERO
                                    : VK10.VK_BLEND_FACTOR_ONE)
                            .dstAlphaBlendFactor(additiveBlend
                                    ? VK10.VK_BLEND_FACTOR_ONE
                                    : VK10.VK_BLEND_FACTOR_ONE_MINUS_SRC_ALPHA)
                            .alphaBlendOp(VK10.VK_BLEND_OP_ADD);

            VkPipelineColorBlendStateCreateInfo colorBlend = VkPipelineColorBlendStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_COLOR_BLEND_STATE_CREATE_INFO)
                    .logicOpEnable(false)
                    .pAttachments(blendAtt);

            VkPipelineDynamicStateCreateInfo dynamicState = VkPipelineDynamicStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_DYNAMIC_STATE_CREATE_INFO)
                    .pDynamicStates(stack.ints(VK10.VK_DYNAMIC_STATE_VIEWPORT, VK10.VK_DYNAMIC_STATE_SCISSOR));

            VkGraphicsPipelineCreateInfo.Buffer info = VkGraphicsPipelineCreateInfo.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_GRAPHICS_PIPELINE_CREATE_INFO)
                    .pStages(stages)
                    .pVertexInputState(vertexInput)
                    .pInputAssemblyState(inputAssembly)
                    .pViewportState(viewportState)
                    .pRasterizationState(raster)
                    .pMultisampleState(multisample)
                    .pDepthStencilState(depthStencil)
                    .pColorBlendState(colorBlend)
                    .pDynamicState(dynamicState)
                    .layout(activePipelineLayout)
                    .renderPass(renderPass)
                    .subpass(0);

            LongBuffer pPipeline = stack.mallocLong(1);
            checkVk(VK10.vkCreateGraphicsPipelines(device, VK10.VK_NULL_HANDLE, info, null, pPipeline),
                    "vkCreateGraphicsPipelines");
            return pPipeline.get(0);
        }
    }

    private long createFramebuffer(long renderPass, long colorView, long depthView, int width, int height) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkFramebufferCreateInfo fbInfo = VkFramebufferCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_FRAMEBUFFER_CREATE_INFO)
                    .renderPass(renderPass)
                    .pAttachments(stack.longs(colorView, depthView))
                    .width(width)
                    .height(height)
                    .layers(1);
            LongBuffer pFb = stack.mallocLong(1);
            checkVk(VK10.vkCreateFramebuffer(device, fbInfo, null, pFb), "vkCreateFramebuffer");
            return pFb.get(0);
        }
    }

    private void createFrameResources() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkCommandBufferAllocateInfo allocInfo = VkCommandBufferAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_ALLOCATE_INFO)
                    .commandPool(commandPool)
                    .level(VK10.VK_COMMAND_BUFFER_LEVEL_PRIMARY)
                    .commandBufferCount(MAX_FRAMES_IN_FLIGHT);
            PointerBuffer pCmds = stack.mallocPointer(MAX_FRAMES_IN_FLIGHT);
            checkVk(VK10.vkAllocateCommandBuffers(device, allocInfo, pCmds), "vkAllocateCommandBuffers");

            for (int i = 0; i < MAX_FRAMES_IN_FLIGHT; i++) {
                commandBuffers[i] = new VkCommandBuffer(pCmds.get(i), device);
                imageAvailableSemaphores[i] = createSemaphore();
                inFlightFences[i] = createFence(true);

                long[] buf = new long[1];
                long[] mem = new long[1];
                createBuffer(VERTEX_BUFFER_BYTES,
                        VK10.VK_BUFFER_USAGE_VERTEX_BUFFER_BIT,
                        VK10.VK_MEMORY_PROPERTY_HOST_VISIBLE_BIT | VK10.VK_MEMORY_PROPERTY_HOST_COHERENT_BIT,
                        buf, mem);
                vertexBuffers[i] = buf[0];
                vertexBufferMemories[i] = mem[0];

                PointerBuffer ppData = stack.mallocPointer(1);
                checkVk(VK10.vkMapMemory(device, mem[0], 0, VERTEX_BUFFER_BYTES, 0, ppData), "vkMapMemory");
                vertexBufferMapped[i] = ppData.getByteBuffer(0, VERTEX_BUFFER_BYTES);
            }
        }
    }

    private long createSemaphore() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkSemaphoreCreateInfo info = VkSemaphoreCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SEMAPHORE_CREATE_INFO);
            LongBuffer pSem = stack.mallocLong(1);
            checkVk(VK10.vkCreateSemaphore(device, info, null, pSem), "vkCreateSemaphore");
            return pSem.get(0);
        }
    }

    private long createFence(boolean signaled) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkFenceCreateInfo info = VkFenceCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_FENCE_CREATE_INFO)
                    .flags(signaled ? VK10.VK_FENCE_CREATE_SIGNALED_BIT : 0);
            LongBuffer pFence = stack.mallocLong(1);
            checkVk(VK10.vkCreateFence(device, info, null, pFence), "vkCreateFence");
            return pFence.get(0);
        }
    }

    private long allocateAndUpdateDescriptorSet(long imageView, long sampler) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkDescriptorSetAllocateInfo allocInfo = VkDescriptorSetAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_ALLOCATE_INFO)
                    .descriptorPool(descriptorPool)
                    .pSetLayouts(stack.longs(descriptorSetLayout));
            LongBuffer pSet = stack.mallocLong(1);
            checkVk(VK10.vkAllocateDescriptorSets(device, allocInfo, pSet), "vkAllocateDescriptorSets");
            long set = pSet.get(0);

            VkDescriptorImageInfo.Buffer imgInfo = VkDescriptorImageInfo.calloc(1, stack)
                    .imageLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL)
                    .imageView(imageView)
                    .sampler(sampler);
            VkWriteDescriptorSet.Buffer write = VkWriteDescriptorSet.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET)
                    .dstSet(set)
                    .dstBinding(0)
                    .dstArrayElement(0)
                    .descriptorType(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .descriptorCount(1)
                    .pImageInfo(imgInfo);
            VK10.vkUpdateDescriptorSets(device, write, null);
            return set;
        }
    }

    private void createBuffer(long size, int usage, int properties, long[] outBuffer, long[] outMemory) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkBufferCreateInfo bufInfo = VkBufferCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_BUFFER_CREATE_INFO)
                    .size(size)
                    .usage(usage)
                    .sharingMode(VK10.VK_SHARING_MODE_EXCLUSIVE);
            LongBuffer pBuf = stack.mallocLong(1);
            checkVk(VK10.vkCreateBuffer(device, bufInfo, null, pBuf), "vkCreateBuffer");
            outBuffer[0] = pBuf.get(0);

            VkMemoryRequirements req = VkMemoryRequirements.calloc(stack);
            VK10.vkGetBufferMemoryRequirements(device, outBuffer[0], req);

            VkMemoryAllocateInfo allocInfo = VkMemoryAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO)
                    .allocationSize(req.size())
                    .memoryTypeIndex(findMemoryType(req.memoryTypeBits(), properties, stack));
            LongBuffer pMem = stack.mallocLong(1);
            checkVk(VK10.vkAllocateMemory(device, allocInfo, null, pMem), "vkAllocateMemory(buffer)");
            outMemory[0] = pMem.get(0);
            checkVk(VK10.vkBindBufferMemory(device, outBuffer[0], outMemory[0], 0), "vkBindBufferMemory");
        }
    }

    private void createImage(
            int width, int height, int format, int tiling, int usage, int properties,
            long[] outImage, long[] outMemory) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageCreateInfo imgInfo = VkImageCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_CREATE_INFO)
                    .imageType(VK10.VK_IMAGE_TYPE_2D)
                    .mipLevels(1)
                    .arrayLayers(1)
                    .format(format)
                    .tiling(tiling)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .usage(usage)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .sharingMode(VK10.VK_SHARING_MODE_EXCLUSIVE);
            imgInfo.extent().set(width, height, 1);

            LongBuffer pImg = stack.mallocLong(1);
            checkVk(VK10.vkCreateImage(device, imgInfo, null, pImg), "vkCreateImage");
            outImage[0] = pImg.get(0);

            VkMemoryRequirements req = VkMemoryRequirements.calloc(stack);
            VK10.vkGetImageMemoryRequirements(device, outImage[0], req);

            VkMemoryAllocateInfo allocInfo = VkMemoryAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO)
                    .allocationSize(req.size())
                    .memoryTypeIndex(findMemoryType(req.memoryTypeBits(), properties, stack));
            LongBuffer pMem = stack.mallocLong(1);
            checkVk(VK10.vkAllocateMemory(device, allocInfo, null, pMem), "vkAllocateMemory(image)");
            outMemory[0] = pMem.get(0);
            checkVk(VK10.vkBindImageMemory(device, outImage[0], outMemory[0], 0), "vkBindImageMemory");
        }
    }

    private long createImageView(long image, int format, int aspectMask) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageViewCreateInfo info = VkImageViewCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_VIEW_CREATE_INFO)
                    .image(image)
                    .viewType(VK10.VK_IMAGE_VIEW_TYPE_2D)
                    .format(format);
            info.subresourceRange()
                    .aspectMask(aspectMask)
                    .baseMipLevel(0)
                    .levelCount(1)
                    .baseArrayLayer(0)
                    .layerCount(1);
            LongBuffer pView = stack.mallocLong(1);
            checkVk(VK10.vkCreateImageView(device, info, null, pView), "vkCreateImageView");
            return pView.get(0);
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
        throw new IllegalStateException("Failed to find suitable Vulkan memory type");
    }

    private VkCommandBuffer beginSingleTimeCommands() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkCommandBufferAllocateInfo allocInfo = VkCommandBufferAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_ALLOCATE_INFO)
                    .commandPool(commandPool)
                    .level(VK10.VK_COMMAND_BUFFER_LEVEL_PRIMARY)
                    .commandBufferCount(1);
            PointerBuffer pCmd = stack.mallocPointer(1);
            checkVk(VK10.vkAllocateCommandBuffers(device, allocInfo, pCmd), "vkAllocateCommandBuffers(oneshot)");
            VkCommandBuffer cmd = new VkCommandBuffer(pCmd.get(0), device);

            VkCommandBufferBeginInfo beginInfo = VkCommandBufferBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_BEGIN_INFO)
                    .flags(VK10.VK_COMMAND_BUFFER_USAGE_ONE_TIME_SUBMIT_BIT);
            checkVk(VK10.vkBeginCommandBuffer(cmd, beginInfo), "vkBeginCommandBuffer(oneshot)");
            return cmd;
        }
    }

    private void endSingleTimeCommands(VkCommandBuffer cmd) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            checkVk(VK10.vkEndCommandBuffer(cmd), "vkEndCommandBuffer(oneshot)");
            VkSubmitInfo submitInfo = VkSubmitInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SUBMIT_INFO)
                    .pCommandBuffers(stack.pointers(cmd));
            checkVk(VK10.vkQueueSubmit(graphicsQueue, submitInfo, VK10.VK_NULL_HANDLE), "vkQueueSubmit(oneshot)");
            checkVk(VK10.vkQueueWaitIdle(graphicsQueue), "vkQueueWaitIdle(oneshot)");
            VK10.vkFreeCommandBuffers(device, commandPool, cmd);
        }
    }

    private void transitionImageLayout(
            VkCommandBuffer cmd, long image, int oldLayout, int newLayout, int aspectMask) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            int srcAccess = 0;
            int dstAccess = 0;
            int srcStage = VK10.VK_PIPELINE_STAGE_TOP_OF_PIPE_BIT;
            int dstStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;

            if (oldLayout == VK10.VK_IMAGE_LAYOUT_UNDEFINED
                    && newLayout == VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL) {
                dstAccess = VK10.VK_ACCESS_TRANSFER_WRITE_BIT;
                srcStage = VK10.VK_PIPELINE_STAGE_TOP_OF_PIPE_BIT;
                dstStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;
            } else if (oldLayout == VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL
                    && newLayout == VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL) {
                srcAccess = VK10.VK_ACCESS_TRANSFER_WRITE_BIT;
                dstAccess = VK10.VK_ACCESS_SHADER_READ_BIT;
                srcStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;
                dstStage = VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT;
            } else if (oldLayout == VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL
                    && newLayout == VK10.VK_IMAGE_LAYOUT_GENERAL) {
                srcAccess = VK10.VK_ACCESS_TRANSFER_WRITE_BIT;
                dstAccess = VK10.VK_ACCESS_HOST_READ_BIT;
                srcStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;
                dstStage = VK10.VK_PIPELINE_STAGE_HOST_BIT;
            } else if (oldLayout == KHRSwapchain.VK_IMAGE_LAYOUT_PRESENT_SRC_KHR
                    && newLayout == VK10.VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL) {
                srcAccess = 0;
                dstAccess = VK10.VK_ACCESS_TRANSFER_READ_BIT;
                srcStage = VK10.VK_PIPELINE_STAGE_TOP_OF_PIPE_BIT;
                dstStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;
            } else if (oldLayout == VK10.VK_IMAGE_LAYOUT_TRANSFER_SRC_OPTIMAL
                    && newLayout == KHRSwapchain.VK_IMAGE_LAYOUT_PRESENT_SRC_KHR) {
                srcAccess = VK10.VK_ACCESS_TRANSFER_READ_BIT;
                dstAccess = 0;
                srcStage = VK10.VK_PIPELINE_STAGE_TRANSFER_BIT;
                dstStage = VK10.VK_PIPELINE_STAGE_BOTTOM_OF_PIPE_BIT;
            }

            VkImageMemoryBarrier.Buffer barrier = VkImageMemoryBarrier.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_MEMORY_BARRIER)
                    .oldLayout(oldLayout)
                    .newLayout(newLayout)
                    .srcQueueFamilyIndex(VK10.VK_QUEUE_FAMILY_IGNORED)
                    .dstQueueFamilyIndex(VK10.VK_QUEUE_FAMILY_IGNORED)
                    .image(image)
                    .srcAccessMask(srcAccess)
                    .dstAccessMask(dstAccess);
            barrier.subresourceRange()
                    .aspectMask(aspectMask)
                    .baseMipLevel(0)
                    .levelCount(1)
                    .baseArrayLayer(0)
                    .layerCount(1);

            VK10.vkCmdPipelineBarrier(cmd, srcStage, dstStage, 0, null, null, barrier);
        }
    }

    private void copyBufferToImage(VkCommandBuffer cmd, long buffer, long image, int width, int height) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkBufferImageCopy.Buffer region = VkBufferImageCopy.calloc(1, stack)
                    .bufferOffset(0)
                    .bufferRowLength(0)
                    .bufferImageHeight(0);
            region.imageSubresource()
                    .aspectMask(VK10.VK_IMAGE_ASPECT_COLOR_BIT)
                    .mipLevel(0)
                    .baseArrayLayer(0)
                    .layerCount(1);
            region.imageOffset().set(0, 0, 0);
            region.imageExtent().set(width, height, 1);
            VK10.vkCmdCopyBufferToImage(cmd, buffer, image, VK10.VK_IMAGE_LAYOUT_TRANSFER_DST_OPTIMAL, region);
        }
    }

    private static void checkVk(int result, String operation) {
        if (result != VK10.VK_SUCCESS) {
            String msg = "Vulkan call failed: " + operation + " (code=" + result + ")";
            Logging.getInstance().addLogMessage(msg);
            throw new IllegalStateException(msg);
        }
    }

    private static int getAutomapPlayerMarkerColor(int floorColor) {
        return (floorColor == EgaColor.EGA_BRIGHT_WHITE || floorColor == EgaColor.EGA_BRIGHT_YELLOW)
                ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_BRIGHT_YELLOW;
    }
}
