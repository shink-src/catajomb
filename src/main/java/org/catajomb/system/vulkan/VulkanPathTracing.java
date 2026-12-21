package org.catajomb.system.vulkan;

import java.nio.FloatBuffer;
import java.nio.LongBuffer;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.Renderable3DScene;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkAttachmentDescription;
import org.lwjgl.vulkan.VkAttachmentReference;
import org.lwjgl.vulkan.VkClearValue;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkCommandBufferAllocateInfo;
import org.lwjgl.vulkan.VkCommandBufferBeginInfo;
import org.lwjgl.vulkan.VkDescriptorImageInfo;
import org.lwjgl.vulkan.VkDescriptorPoolCreateInfo;
import org.lwjgl.vulkan.VkDescriptorPoolSize;
import org.lwjgl.vulkan.VkDescriptorSetAllocateInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkFramebufferCreateInfo;
import org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo;
import org.lwjgl.vulkan.VkImageCreateInfo;
import org.lwjgl.vulkan.VkImageMemoryBarrier;
import org.lwjgl.vulkan.VkImageViewCreateInfo;
import org.lwjgl.vulkan.VkMemoryAllocateInfo;
import org.lwjgl.vulkan.VkMemoryRequirements;
import org.lwjgl.vulkan.VkPhysicalDevice;
import org.lwjgl.vulkan.VkPhysicalDeviceMemoryProperties;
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
import org.lwjgl.vulkan.VkPushConstantRange;
import org.lwjgl.vulkan.VkQueue;
import org.lwjgl.vulkan.VkRect2D;
import org.lwjgl.vulkan.VkRenderPassBeginInfo;
import org.lwjgl.vulkan.VkRenderPassCreateInfo;
import org.lwjgl.vulkan.VkSubmitInfo;
import org.lwjgl.vulkan.VkSubpassDependency;
import org.lwjgl.vulkan.VkSubpassDescription;
import org.lwjgl.vulkan.VkVertexInputAttributeDescription;
import org.lwjgl.vulkan.VkVertexInputBindingDescription;
import org.lwjgl.vulkan.VkViewport;
import org.lwjgl.vulkan.VkWriteDescriptorSet;

/**
 * Manages the multi-pass hardware-assisted Vulkan path tracing and RT denoising pipeline:
 * <ol>
 *   <li>Primary visibility + path tracing or temporally jittered RT into 4-MRT offscreen G-buffer.</li>
 *   <li>Temporal reprojection &amp; variance-clamped accumulation into ping-pong history buffers.</li>
 *   <li>Multi-scale À-Trous wavelet spatial denoising on demodulated lighting.</li>
 *   <li>Albedo remodulation, IGN volumetric fog, optional ACES tone map, and exact depth write.</li>
 * </ol>
 */
public final class VulkanPathTracing {
    private static final int VERTEX_STRIDE = 9 * Float.BYTES; // pos3 + uv2 + normalFlag4
    private static final int PUSH_CONSTANT_BYTES = 80; // mat4 (64) + vec4 (16)
    private static final int ATROUS_PUSH_CONSTANT_BYTES = 16; // vec4 (invW, invH, stepSize, strength)
    private static final float DISPLAY_EXPOSURE = 1.05f;
    private static final float TELEPORT_RESET_DIST_SQ = 2.5f * 2.5f;

    private static final class ImageAttachment {
        long image;
        long memory;
        long view;
        int format;
    }

    private static final class TraceTarget {
        int width;
        int height;
        ImageAttachment lighting;
        ImageAttachment worldPos;
        ImageAttachment normal;
        ImageAttachment albedo;
        ImageAttachment depth;
        long framebuffer;
    }

    private static final class HistoryTarget {
        int width;
        int height;
        ImageAttachment accumLighting;
        ImageAttachment worldPos;
        ImageAttachment normal;
        long framebuffer;
    }

    private static final class DenoiseTarget {
        int width;
        int height;
        ImageAttachment filteredLighting;
        long framebuffer;
    }

    private VkPhysicalDevice physicalDevice;
    private VkDevice device;
    private VkQueue graphicsQueue;
    private long commandPool = VK10.VK_NULL_HANDLE;
    private int depthFormat = VK10.VK_FORMAT_D32_SFLOAT;
    private long samplerNearest = VK10.VK_NULL_HANDLE;
    private long samplerLinear = VK10.VK_NULL_HANDLE;

    private long rtVertShaderModule = VK10.VK_NULL_HANDLE;
    private long ptFragShaderModule = VK10.VK_NULL_HANDLE;
    private long rtMrtFragShaderModule = VK10.VK_NULL_HANDLE;
    private long postVertShaderModule = VK10.VK_NULL_HANDLE;
    private long temporalFragShaderModule = VK10.VK_NULL_HANDLE;
    private long atrousFragShaderModule = VK10.VK_NULL_HANDLE;
    private long displayFragShaderModule = VK10.VK_NULL_HANDLE;

    private long traceRenderPass = VK10.VK_NULL_HANDLE;
    private long temporalRenderPass = VK10.VK_NULL_HANDLE;
    private long denoiseRenderPass = VK10.VK_NULL_HANDLE;

    private long temporalDescSetLayout = VK10.VK_NULL_HANDLE;
    private long atrousDescSetLayout = VK10.VK_NULL_HANDLE;
    private long displayDescSetLayout = VK10.VK_NULL_HANDLE;
    private long descriptorPool = VK10.VK_NULL_HANDLE;
    private long temporalPipelineLayout = VK10.VK_NULL_HANDLE;
    private long atrousPipelineLayout = VK10.VK_NULL_HANDLE;
    private long displayPipelineLayout = VK10.VK_NULL_HANDLE;

    private long ptWallCullPipeline = VK10.VK_NULL_HANDLE;
    private long ptTileNoWritePipeline = VK10.VK_NULL_HANDLE;
    private long ptSpriteCutoutPipeline = VK10.VK_NULL_HANDLE;
    private long rtMrtWallCullPipeline = VK10.VK_NULL_HANDLE;
    private long rtMrtTileNoWritePipeline = VK10.VK_NULL_HANDLE;
    private long rtMrtSpriteCutoutPipeline = VK10.VK_NULL_HANDLE;
    private long temporalPipeline = VK10.VK_NULL_HANDLE;
    private long atrousPipeline = VK10.VK_NULL_HANDLE;
    private long offscreenDisplayPipeline = VK10.VK_NULL_HANDLE;
    private long mainDisplayPipeline = VK10.VK_NULL_HANDLE;

    private TraceTarget currTarget;
    private final HistoryTarget[] history = new HistoryTarget[2];
    private final DenoiseTarget[] denoiseTargets = new DenoiseTarget[2];
    private final long[] temporalDescSets = new long[2];
    private final long[] atrousFromHistoryDescSets = new long[2];
    private final long[] atrousFromPingDescSets = new long[2];
    private final long[] displayDescSets = new long[2];
    private final long[] displayDenoisedDescSets = new long[2];

    private int readSlot = 0;
    private int lastDenoiseOutputSlot = -1;
    private boolean historyValid = false;
    private float[] prevViewProj = Matrix4f.identity();
    private float prevCamX = 0.0f;
    private float prevCamY = 0.0f;
    private float prevWallHeight = 1.0f;
    private boolean prevDepthShading = true;
    private boolean prevPathTracing = false;

    public static int getAtrousIterations(int denoisingMode) {
        return switch (denoisingMode) {
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD -> 2;
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH -> 3;
            default -> 0;
        };
    }

    public static float getMaxAccumFrames(boolean isPathTracing, int denoisingMode) {
        return switch (denoisingMode) {
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD -> isPathTracing ? 16.0f : 12.0f;
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH -> isPathTracing ? 24.0f : 20.0f;
            default -> 1.0f;
        };
    }

    public static int getFogSteps(int denoisingMode) {
        return switch (denoisingMode) {
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD -> 16;
            case ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH -> 24;
            default -> 10;
        };
    }

    public static boolean shouldResetHistory(
            boolean hasHistory,
            float prevCamX,
            float prevCamY,
            float currCamX,
            float currCamY,
            float prevWallHeight,
            float currWallHeight,
            boolean prevDepthShading,
            boolean currDepthShading) {
        return shouldResetHistory(
                hasHistory, prevCamX, prevCamY, currCamX, currCamY,
                prevWallHeight, currWallHeight, prevDepthShading, currDepthShading,
                true, true);
    }

    public static boolean shouldResetHistory(
            boolean hasHistory,
            float prevCamX,
            float prevCamY,
            float currCamX,
            float currCamY,
            float prevWallHeight,
            float currWallHeight,
            boolean prevDepthShading,
            boolean currDepthShading,
            boolean prevPathTracing,
            boolean currPathTracing) {
        if (!hasHistory) {
            return true;
        }
        if (prevPathTracing != currPathTracing) {
            return true;
        }
        if (Math.abs(prevWallHeight - currWallHeight) > 1e-4f) {
            return true;
        }
        if (prevDepthShading != currDepthShading) {
            return true;
        }
        float dx = currCamX - prevCamX;
        float dy = currCamY - prevCamY;
        return (dx * dx + dy * dy) > TELEPORT_RESET_DIST_SQ;
    }

    public static float computeSkyEmissionStrength(int ceilingColor, int floorColor) {
        return switch (ceilingColor) {
            case EgaColor.EGA_BRIGHT_WHITE -> 1.35f;
            case EgaColor.EGA_BRIGHT_YELLOW -> 1.10f;
            case EgaColor.EGA_BRIGHT_CYAN -> 0.95f;
            case EgaColor.EGA_BRIGHT_BLUE -> 0.75f;
            case EgaColor.EGA_CYAN -> 0.65f;
            case EgaColor.EGA_LIGHT_GRAY -> 0.55f;
            case EgaColor.EGA_BLUE -> 0.40f;
            default -> 0.0f;
        };
    }

    public void init(
            VkPhysicalDevice physicalDevice,
            VkDevice device,
            VkQueue graphicsQueue,
            long commandPool,
            int depthFormat,
            long samplerNearest,
            long samplerLinear,
            long rtVertShaderModule,
            long rtPipelineLayout,
            long rtDescriptorSetLayout) {
        this.physicalDevice = physicalDevice;
        this.device = device;
        this.graphicsQueue = graphicsQueue;
        this.commandPool = commandPool;
        this.depthFormat = depthFormat;
        this.samplerNearest = samplerNearest;
        this.samplerLinear = samplerLinear;
        this.rtVertShaderModule = rtVertShaderModule;

        byte[] ptFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_pt.frag.spv");
        byte[] rtMrtFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_rt_mrt.frag.spv");
        byte[] postVertCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_pt_post.vert.spv");
        byte[] temporalFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_pt_temporal.frag.spv");
        byte[] atrousFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_pt_atrous.frag.spv");
        byte[] displayFragCode = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_pt_display.frag.spv");

        ptFragShaderModule = VulkanShaderLoader.createShaderModule(device, ptFragCode);
        rtMrtFragShaderModule = VulkanShaderLoader.createShaderModule(device, rtMrtFragCode);
        postVertShaderModule = VulkanShaderLoader.createShaderModule(device, postVertCode);
        temporalFragShaderModule = VulkanShaderLoader.createShaderModule(device, temporalFragCode);
        atrousFragShaderModule = VulkanShaderLoader.createShaderModule(device, atrousFragCode);
        displayFragShaderModule = VulkanShaderLoader.createShaderModule(device, displayFragCode);

        traceRenderPass = createTraceRenderPass();
        temporalRenderPass = createTemporalRenderPass();
        denoiseRenderPass = createDenoiseRenderPass();
        createDescriptorsAndLayouts(rtDescriptorSetLayout);

        ptWallCullPipeline = createTracePipeline(ptFragShaderModule, rtPipelineLayout, true, true, VK10.VK_CULL_MODE_BACK_BIT);
        ptTileNoWritePipeline = createTracePipeline(ptFragShaderModule, rtPipelineLayout, true, false, VK10.VK_CULL_MODE_NONE);
        ptSpriteCutoutPipeline = createTracePipeline(ptFragShaderModule, rtPipelineLayout, true, true, VK10.VK_CULL_MODE_NONE);
        rtMrtWallCullPipeline = createTracePipeline(rtMrtFragShaderModule, rtPipelineLayout, true, true, VK10.VK_CULL_MODE_BACK_BIT);
        rtMrtTileNoWritePipeline = createTracePipeline(rtMrtFragShaderModule, rtPipelineLayout, true, false, VK10.VK_CULL_MODE_NONE);
        rtMrtSpriteCutoutPipeline = createTracePipeline(rtMrtFragShaderModule, rtPipelineLayout, true, true, VK10.VK_CULL_MODE_NONE);
        temporalPipeline = createTemporalPipeline();
        atrousPipeline = createAtrousPipeline();
    }

    public void createOffscreenDisplayPipeline(long offscreenRenderPass) {
        destroyOffscreenDisplayPipeline();
        offscreenDisplayPipeline = createDisplayPipeline(offscreenRenderPass);
    }

    public void destroyOffscreenDisplayPipeline() {
        if (device != null && offscreenDisplayPipeline != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipeline(device, offscreenDisplayPipeline, null);
            offscreenDisplayPipeline = VK10.VK_NULL_HANDLE;
        }
    }

    public void recreateMainDisplayPipeline(long mainRenderPass) {
        destroyMainDisplayPipeline();
        mainDisplayPipeline = createDisplayPipeline(mainRenderPass);
    }

    public void destroyMainDisplayPipeline() {
        if (device != null && mainDisplayPipeline != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipeline(device, mainDisplayPipeline, null);
            mainDisplayPipeline = VK10.VK_NULL_HANDLE;
        }
    }

    public long getWallPipeline() {
        return ptWallCullPipeline;
    }

    public long getTilePipeline() {
        return ptTileNoWritePipeline;
    }

    public long getSpritePipeline() {
        return ptSpriteCutoutPipeline;
    }

    public long getRtMrtWallPipeline() {
        return rtMrtWallCullPipeline;
    }

    public long getRtMrtTilePipeline() {
        return rtMrtTileNoWritePipeline;
    }

    public long getRtMrtSpritePipeline() {
        return rtMrtSpriteCutoutPipeline;
    }

    public void invalidateHistory() {
        historyValid = false;
        lastDenoiseOutputSlot = -1;
    }

    public void ensureTargets(int width, int height) {
        int w = Math.max(1, width);
        int h = Math.max(1, height);
        if (currTarget != null && currTarget.width == w && currTarget.height == h) {
            return;
        }

        VK10.vkDeviceWaitIdle(device);
        destroyTargets();

        currTarget = createTraceTarget(w, h);
        history[0] = createHistoryTarget(w, h);
        history[1] = createHistoryTarget(w, h);
        denoiseTargets[0] = createDenoiseTarget(w, h);
        denoiseTargets[1] = createDenoiseTarget(w, h);

        // Transition both ping-pong history & denoise targets to SHADER_READ_ONLY_OPTIMAL before first read.
        VkCommandBuffer cmd = beginSingleTimeCommands();
        for (HistoryTarget ht : history) {
            transitionToShaderRead(cmd, ht.accumLighting.image);
            transitionToShaderRead(cmd, ht.worldPos.image);
            transitionToShaderRead(cmd, ht.normal.image);
        }
        for (DenoiseTarget dt : denoiseTargets) {
            transitionToShaderRead(cmd, dt.filteredLighting.image);
        }
        endSingleTimeCommands(cmd);

        updateTemporalDescriptorSet(temporalDescSets[0], currTarget, history[1]);
        updateTemporalDescriptorSet(temporalDescSets[1], currTarget, history[0]);
        updateAtrousDescriptorSet(atrousFromHistoryDescSets[0], history[0].accumLighting.view, currTarget);
        updateAtrousDescriptorSet(atrousFromHistoryDescSets[1], history[1].accumLighting.view, currTarget);
        updateAtrousDescriptorSet(atrousFromPingDescSets[0], denoiseTargets[0].filteredLighting.view, currTarget);
        updateAtrousDescriptorSet(atrousFromPingDescSets[1], denoiseTargets[1].filteredLighting.view, currTarget);
        updateDisplayDescriptorSet(displayDescSets[0], history[0].accumLighting.view, currTarget);
        updateDisplayDescriptorSet(displayDescSets[1], history[1].accumLighting.view, currTarget);
        updateDisplayDescriptorSet(displayDenoisedDescSets[0], denoiseTargets[0].filteredLighting.view, currTarget);
        updateDisplayDescriptorSet(displayDenoisedDescSets[1], denoiseTargets[1].filteredLighting.view, currTarget);

        readSlot = 0;
        invalidateHistory();
    }

    public void beginTracePass(VkCommandBuffer cmd) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkClearValue.Buffer clears = VkClearValue.calloc(5, stack);
            clears.get(0).color().float32(stack.floats(0.0f, 0.0f, 0.0f, 0.0f));
            clears.get(1).color().float32(stack.floats(0.0f, 0.0f, 0.0f, -1.0f));
            clears.get(2).color().float32(stack.floats(0.0f, 0.0f, 0.0f, 1.0f));
            clears.get(3).color().float32(stack.floats(0.0f, 0.0f, 0.0f, 1.0f));
            clears.get(4).depthStencil().set(1.0f, 0);

            VkRenderPassBeginInfo begin = VkRenderPassBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_BEGIN_INFO)
                    .renderPass(traceRenderPass)
                    .framebuffer(currTarget.framebuffer)
                    .pClearValues(clears);
            begin.renderArea().offset().set(0, 0);
            begin.renderArea().extent().set(currTarget.width, currTarget.height);
            VK10.vkCmdBeginRenderPass(cmd, begin, VK10.VK_SUBPASS_CONTENTS_INLINE);
        }
    }

    public void recordTemporalPass(
            VkCommandBuffer cmd,
            Renderable3DScene scene,
            float[] currMvp,
            boolean isPathTracing,
            int denoisingMode) {
        float currCamX = scene.getCameraX();
        float currCamY = scene.getCameraY();
        float currWallHeight = scene.getWallHeight();
        boolean currDepthShading = scene.getDepthShading();

        boolean denoiseEnabled = denoisingMode != ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF;
        boolean reset = !denoiseEnabled || shouldResetHistory(
                historyValid, prevCamX, prevCamY, currCamX, currCamY,
                prevWallHeight, currWallHeight, prevDepthShading, currDepthShading,
                prevPathTracing, isPathTracing);
        float maxFrames = getMaxAccumFrames(isPathTracing, denoisingMode);
        int writeSlot = 1 - readSlot;
        HistoryTarget dst = history[writeSlot];

        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkRenderPassBeginInfo begin = VkRenderPassBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_BEGIN_INFO)
                    .renderPass(temporalRenderPass)
                    .framebuffer(dst.framebuffer);
            begin.renderArea().offset().set(0, 0);
            begin.renderArea().extent().set(dst.width, dst.height);
            VK10.vkCmdBeginRenderPass(cmd, begin, VK10.VK_SUBPASS_CONTENTS_INLINE);

            setViewportAndScissor(cmd, 0, 0, dst.width, dst.height, stack);
            VK10.vkCmdBindPipeline(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, temporalPipeline);
            VK10.vkCmdBindDescriptorSets(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, temporalPipelineLayout,
                    0, stack.longs(temporalDescSets[writeSlot]), null);

            FloatBuffer push = stack.mallocFloat(20);
            push.put(prevViewProj);
            push.put(reset ? 0.0f : 1.0f);
            push.put(1.0f / dst.width);
            push.put(1.0f / dst.height);
            push.put(maxFrames);
            push.flip();
            VK10.vkCmdPushConstants(cmd, temporalPipelineLayout, VK10.VK_SHADER_STAGE_FRAGMENT_BIT, 0, push);

            VK10.vkCmdDraw(cmd, 3, 1, 0, 0);
            VK10.vkCmdEndRenderPass(cmd);
        }

        readSlot = writeSlot;
        lastDenoiseOutputSlot = -1;
        prevViewProj = Matrix4f.copy(currMvp);
        prevCamX = currCamX;
        prevCamY = currCamY;
        prevWallHeight = currWallHeight;
        prevDepthShading = currDepthShading;
        prevPathTracing = isPathTracing;
        historyValid = denoiseEnabled;
    }

    public void recordAtrousPasses(VkCommandBuffer cmd, int denoisingMode) {
        int iters = getAtrousIterations(denoisingMode);
        if (iters <= 0 || currTarget == null) {
            lastDenoiseOutputSlot = -1;
            return;
        }
        float strength = (denoisingMode == ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH) ? 1.4f : 1.0f;
        int w = currTarget.width;
        int h = currTarget.height;
        float invW = 1.0f / w;
        float invH = 1.0f / h;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            for (int i = 0; i < iters; i++) {
                int dstSlot = i & 1;
                long srcDescSet = (i == 0)
                        ? atrousFromHistoryDescSets[readSlot]
                        : atrousFromPingDescSets[1 - dstSlot];
                float stepSize = (float) (1 << i);
                DenoiseTarget dst = denoiseTargets[dstSlot];

                VkRenderPassBeginInfo begin = VkRenderPassBeginInfo.calloc(stack)
                        .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_BEGIN_INFO)
                        .renderPass(denoiseRenderPass)
                        .framebuffer(dst.framebuffer);
                begin.renderArea().offset().set(0, 0);
                begin.renderArea().extent().set(w, h);
                VK10.vkCmdBeginRenderPass(cmd, begin, VK10.VK_SUBPASS_CONTENTS_INLINE);

                setViewportAndScissor(cmd, 0, 0, w, h, stack);
                VK10.vkCmdBindPipeline(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, atrousPipeline);
                VK10.vkCmdBindDescriptorSets(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, atrousPipelineLayout,
                        0, stack.longs(srcDescSet), null);

                FloatBuffer push = stack.mallocFloat(4);
                push.put(invW).put(invH).put(stepSize).put(strength).flip();
                VK10.vkCmdPushConstants(cmd, atrousPipelineLayout, VK10.VK_SHADER_STAGE_FRAGMENT_BIT, 0, push);

                VK10.vkCmdDraw(cmd, 3, 1, 0, 0);
                VK10.vkCmdEndRenderPass(cmd);

                lastDenoiseOutputSlot = dstSlot;
            }
        }
    }

    public void recordDisplayPass(
            VkCommandBuffer cmd,
            boolean offscreen,
            long rtDescriptorSet,
            float[] currMvp,
            int vpX,
            int vpY,
            int vpW,
            int vpH,
            boolean isPathTracing,
            int denoisingMode) {
        long pipeline = offscreen ? offscreenDisplayPipeline : mainDisplayPipeline;
        if (pipeline == VK10.VK_NULL_HANDLE || currTarget == null) {
            return;
        }
        long displaySet = (lastDenoiseOutputSlot >= 0)
                ? displayDenoisedDescSets[lastDenoiseOutputSlot]
                : displayDescSets[readSlot];
        try (MemoryStack stack = MemoryStack.stackPush()) {
            setViewportAndScissor(cmd, vpX, vpY, vpW, vpH, stack);
            VK10.vkCmdBindPipeline(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, pipeline);
            VK10.vkCmdBindDescriptorSets(cmd, VK10.VK_PIPELINE_BIND_POINT_GRAPHICS, displayPipelineLayout,
                    0, stack.longs(displaySet, rtDescriptorSet), null);

            FloatBuffer push = stack.mallocFloat(20);
            push.put(currMvp);
            push.put(1.0f / currTarget.width);
            push.put((float) getFogSteps(denoisingMode));
            push.put(isPathTracing ? DISPLAY_EXPOSURE : 1.0f);
            push.put(isPathTracing ? 1.0f : 0.0f);
            push.flip();
            VK10.vkCmdPushConstants(cmd, displayPipelineLayout, VK10.VK_SHADER_STAGE_FRAGMENT_BIT, 0, push);

            VK10.vkCmdDraw(cmd, 3, 1, 0, 0);
        }
    }

    public void destroy() {
        if (device == null) {
            return;
        }
        destroyTargets();
        destroyMainDisplayPipeline();
        destroyOffscreenDisplayPipeline();
        destroyPipeline(ptWallCullPipeline);
        ptWallCullPipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(ptTileNoWritePipeline);
        ptTileNoWritePipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(ptSpriteCutoutPipeline);
        ptSpriteCutoutPipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtMrtWallCullPipeline);
        rtMrtWallCullPipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtMrtTileNoWritePipeline);
        rtMrtTileNoWritePipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(rtMrtSpriteCutoutPipeline);
        rtMrtSpriteCutoutPipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(temporalPipeline);
        temporalPipeline = VK10.VK_NULL_HANDLE;
        destroyPipeline(atrousPipeline);
        atrousPipeline = VK10.VK_NULL_HANDLE;

        if (temporalPipelineLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipelineLayout(device, temporalPipelineLayout, null);
            temporalPipelineLayout = VK10.VK_NULL_HANDLE;
        }
        if (atrousPipelineLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipelineLayout(device, atrousPipelineLayout, null);
            atrousPipelineLayout = VK10.VK_NULL_HANDLE;
        }
        if (displayPipelineLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipelineLayout(device, displayPipelineLayout, null);
            displayPipelineLayout = VK10.VK_NULL_HANDLE;
        }
        if (descriptorPool != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorPool(device, descriptorPool, null);
            descriptorPool = VK10.VK_NULL_HANDLE;
        }
        if (temporalDescSetLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorSetLayout(device, temporalDescSetLayout, null);
            temporalDescSetLayout = VK10.VK_NULL_HANDLE;
        }
        if (atrousDescSetLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorSetLayout(device, atrousDescSetLayout, null);
            atrousDescSetLayout = VK10.VK_NULL_HANDLE;
        }
        if (displayDescSetLayout != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyDescriptorSetLayout(device, displayDescSetLayout, null);
            displayDescSetLayout = VK10.VK_NULL_HANDLE;
        }
        if (traceRenderPass != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyRenderPass(device, traceRenderPass, null);
            traceRenderPass = VK10.VK_NULL_HANDLE;
        }
        if (temporalRenderPass != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyRenderPass(device, temporalRenderPass, null);
            temporalRenderPass = VK10.VK_NULL_HANDLE;
        }
        if (denoiseRenderPass != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyRenderPass(device, denoiseRenderPass, null);
            denoiseRenderPass = VK10.VK_NULL_HANDLE;
        }
        if (ptFragShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, ptFragShaderModule, null);
            ptFragShaderModule = VK10.VK_NULL_HANDLE;
        }
        if (rtMrtFragShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, rtMrtFragShaderModule, null);
            rtMrtFragShaderModule = VK10.VK_NULL_HANDLE;
        }
        if (postVertShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, postVertShaderModule, null);
            postVertShaderModule = VK10.VK_NULL_HANDLE;
        }
        if (temporalFragShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, temporalFragShaderModule, null);
            temporalFragShaderModule = VK10.VK_NULL_HANDLE;
        }
        if (atrousFragShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, atrousFragShaderModule, null);
            atrousFragShaderModule = VK10.VK_NULL_HANDLE;
        }
        if (displayFragShaderModule != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyShaderModule(device, displayFragShaderModule, null);
            displayFragShaderModule = VK10.VK_NULL_HANDLE;
        }
        device = null;
    }

    private long createTraceRenderPass() {
        int[] formats = {
                VK10.VK_FORMAT_R16G16B16A16_SFLOAT,
                VK10.VK_FORMAT_R32G32B32A32_SFLOAT,
                VK10.VK_FORMAT_R16G16B16A16_SFLOAT,
                VK10.VK_FORMAT_R16G16B16A16_SFLOAT
        };
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkAttachmentDescription.Buffer atts = VkAttachmentDescription.calloc(5, stack);
            VkAttachmentReference.Buffer colorRefs = VkAttachmentReference.calloc(4, stack);
            for (int i = 0; i < 4; i++) {
                atts.get(i)
                        .format(formats[i])
                        .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                        .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_CLEAR)
                        .storeOp(VK10.VK_ATTACHMENT_STORE_OP_STORE)
                        .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                        .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                        .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                        .finalLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL);
                colorRefs.get(i)
                        .attachment(i)
                        .layout(VK10.VK_IMAGE_LAYOUT_COLOR_ATTACHMENT_OPTIMAL);
            }
            atts.get(4)
                    .format(depthFormat)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_CLEAR)
                    .storeOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                    .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .finalLayout(VK10.VK_IMAGE_LAYOUT_DEPTH_STENCIL_ATTACHMENT_OPTIMAL);
            VkAttachmentReference depthRef = VkAttachmentReference.calloc(stack)
                    .attachment(4)
                    .layout(VK10.VK_IMAGE_LAYOUT_DEPTH_STENCIL_ATTACHMENT_OPTIMAL);

            VkSubpassDescription.Buffer subpass = VkSubpassDescription.calloc(1, stack)
                    .pipelineBindPoint(VK10.VK_PIPELINE_BIND_POINT_GRAPHICS)
                    .colorAttachmentCount(4)
                    .pColorAttachments(colorRefs)
                    .pDepthStencilAttachment(depthRef);

            VkSubpassDependency.Buffer deps = VkSubpassDependency.calloc(2, stack);
            deps.get(0)
                    .srcSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .dstSubpass(0)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT
                            | VK10.VK_PIPELINE_STAGE_EARLY_FRAGMENT_TESTS_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT
                            | VK10.VK_ACCESS_DEPTH_STENCIL_ATTACHMENT_WRITE_BIT);
            deps.get(1)
                    .srcSubpass(0)
                    .dstSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT);

            VkRenderPassCreateInfo info = VkRenderPassCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_CREATE_INFO)
                    .pAttachments(atts)
                    .pSubpasses(subpass)
                    .pDependencies(deps);
            LongBuffer pRp = stack.mallocLong(1);
            checkVk(VK10.vkCreateRenderPass(device, info, null, pRp), "vkCreateRenderPass(PT trace)");
            return pRp.get(0);
        }
    }

    private long createTemporalRenderPass() {
        int[] formats = {
                VK10.VK_FORMAT_R16G16B16A16_SFLOAT,
                VK10.VK_FORMAT_R32G32B32A32_SFLOAT,
                VK10.VK_FORMAT_R16G16B16A16_SFLOAT
        };
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkAttachmentDescription.Buffer atts = VkAttachmentDescription.calloc(3, stack);
            VkAttachmentReference.Buffer colorRefs = VkAttachmentReference.calloc(3, stack);
            for (int i = 0; i < 3; i++) {
                atts.get(i)
                        .format(formats[i])
                        .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                        .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                        .storeOp(VK10.VK_ATTACHMENT_STORE_OP_STORE)
                        .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                        .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                        .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                        .finalLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL);
                colorRefs.get(i)
                        .attachment(i)
                        .layout(VK10.VK_IMAGE_LAYOUT_COLOR_ATTACHMENT_OPTIMAL);
            }

            VkSubpassDescription.Buffer subpass = VkSubpassDescription.calloc(1, stack)
                    .pipelineBindPoint(VK10.VK_PIPELINE_BIND_POINT_GRAPHICS)
                    .colorAttachmentCount(3)
                    .pColorAttachments(colorRefs);

            VkSubpassDependency.Buffer deps = VkSubpassDependency.calloc(2, stack);
            deps.get(0)
                    .srcSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .dstSubpass(0)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT);
            deps.get(1)
                    .srcSubpass(0)
                    .dstSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT);

            VkRenderPassCreateInfo info = VkRenderPassCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_CREATE_INFO)
                    .pAttachments(atts)
                    .pSubpasses(subpass)
                    .pDependencies(deps);
            LongBuffer pRp = stack.mallocLong(1);
            checkVk(VK10.vkCreateRenderPass(device, info, null, pRp), "vkCreateRenderPass(PT temporal)");
            return pRp.get(0);
        }
    }

    private long createDenoiseRenderPass() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkAttachmentDescription.Buffer att = VkAttachmentDescription.calloc(1, stack)
                    .format(VK10.VK_FORMAT_R16G16B16A16_SFLOAT)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .loadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                    .storeOp(VK10.VK_ATTACHMENT_STORE_OP_STORE)
                    .stencilLoadOp(VK10.VK_ATTACHMENT_LOAD_OP_DONT_CARE)
                    .stencilStoreOp(VK10.VK_ATTACHMENT_STORE_OP_DONT_CARE)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .finalLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL);
            VkAttachmentReference.Buffer colorRef = VkAttachmentReference.calloc(1, stack)
                    .attachment(0)
                    .layout(VK10.VK_IMAGE_LAYOUT_COLOR_ATTACHMENT_OPTIMAL);
            VkSubpassDescription.Buffer subpass = VkSubpassDescription.calloc(1, stack)
                    .pipelineBindPoint(VK10.VK_PIPELINE_BIND_POINT_GRAPHICS)
                    .colorAttachmentCount(1)
                    .pColorAttachments(colorRef);

            VkSubpassDependency.Buffer deps = VkSubpassDependency.calloc(2, stack);
            deps.get(0)
                    .srcSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .dstSubpass(0)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT);
            deps.get(1)
                    .srcSubpass(0)
                    .dstSubpass(VK10.VK_SUBPASS_EXTERNAL)
                    .srcStageMask(VK10.VK_PIPELINE_STAGE_COLOR_ATTACHMENT_OUTPUT_BIT)
                    .srcAccessMask(VK10.VK_ACCESS_COLOR_ATTACHMENT_WRITE_BIT)
                    .dstStageMask(VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT)
                    .dstAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT);

            VkRenderPassCreateInfo info = VkRenderPassCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_RENDER_PASS_CREATE_INFO)
                    .pAttachments(att)
                    .pSubpasses(subpass)
                    .pDependencies(deps);
            LongBuffer pRp = stack.mallocLong(1);
            checkVk(VK10.vkCreateRenderPass(device, info, null, pRp), "vkCreateRenderPass(PT denoise)");
            return pRp.get(0);
        }
    }

    private void createDescriptorsAndLayouts(long rtDescriptorSetLayout) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            temporalDescSetLayout = createSamplerSetLayout(6, stack);
            atrousDescSetLayout = createSamplerSetLayout(3, stack);
            displayDescSetLayout = createSamplerSetLayout(4, stack);

            VkDescriptorPoolSize.Buffer poolSize = VkDescriptorPoolSize.calloc(1, stack)
                    .type(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .descriptorCount(2 * 6 + 4 * 3 + 4 * 4);
            VkDescriptorPoolCreateInfo poolInfo = VkDescriptorPoolCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_POOL_CREATE_INFO)
                    .pPoolSizes(poolSize)
                    .maxSets(10);
            LongBuffer pPool = stack.mallocLong(1);
            checkVk(VK10.vkCreateDescriptorPool(device, poolInfo, null, pPool), "vkCreateDescriptorPool(PT)");
            descriptorPool = pPool.get(0);

            VkPushConstantRange.Buffer pushRange = VkPushConstantRange.calloc(1, stack)
                    .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT)
                    .offset(0)
                    .size(PUSH_CONSTANT_BYTES);
            VkPushConstantRange.Buffer atrousPushRange = VkPushConstantRange.calloc(1, stack)
                    .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT)
                    .offset(0)
                    .size(ATROUS_PUSH_CONSTANT_BYTES);

            VkPipelineLayoutCreateInfo tempPl = VkPipelineLayoutCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO)
                    .pSetLayouts(stack.longs(temporalDescSetLayout))
                    .pPushConstantRanges(pushRange);
            LongBuffer pTempPl = stack.mallocLong(1);
            checkVk(VK10.vkCreatePipelineLayout(device, tempPl, null, pTempPl), "vkCreatePipelineLayout(PT temporal)");
            temporalPipelineLayout = pTempPl.get(0);

            VkPipelineLayoutCreateInfo atrousPl = VkPipelineLayoutCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO)
                    .pSetLayouts(stack.longs(atrousDescSetLayout))
                    .pPushConstantRanges(atrousPushRange);
            LongBuffer pAtrousPl = stack.mallocLong(1);
            checkVk(VK10.vkCreatePipelineLayout(device, atrousPl, null, pAtrousPl), "vkCreatePipelineLayout(PT atrous)");
            atrousPipelineLayout = pAtrousPl.get(0);

            VkPipelineLayoutCreateInfo dispPl = VkPipelineLayoutCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO)
                    .pSetLayouts(stack.longs(displayDescSetLayout, rtDescriptorSetLayout))
                    .pPushConstantRanges(pushRange);
            LongBuffer pDispPl = stack.mallocLong(1);
            checkVk(VK10.vkCreatePipelineLayout(device, dispPl, null, pDispPl), "vkCreatePipelineLayout(PT display)");
            displayPipelineLayout = pDispPl.get(0);

            VkDescriptorSetAllocateInfo alloc = VkDescriptorSetAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_ALLOCATE_INFO)
                    .descriptorPool(descriptorPool)
                    .pSetLayouts(stack.longs(
                            temporalDescSetLayout, temporalDescSetLayout,
                            atrousDescSetLayout, atrousDescSetLayout,
                            atrousDescSetLayout, atrousDescSetLayout,
                            displayDescSetLayout, displayDescSetLayout,
                            displayDescSetLayout, displayDescSetLayout));
            LongBuffer pSets = stack.mallocLong(10);
            checkVk(VK10.vkAllocateDescriptorSets(device, alloc, pSets), "vkAllocateDescriptorSets(PT)");
            temporalDescSets[0] = pSets.get(0);
            temporalDescSets[1] = pSets.get(1);
            atrousFromHistoryDescSets[0] = pSets.get(2);
            atrousFromHistoryDescSets[1] = pSets.get(3);
            atrousFromPingDescSets[0] = pSets.get(4);
            atrousFromPingDescSets[1] = pSets.get(5);
            displayDescSets[0] = pSets.get(6);
            displayDescSets[1] = pSets.get(7);
            displayDenoisedDescSets[0] = pSets.get(8);
            displayDenoisedDescSets[1] = pSets.get(9);
        }
    }

    private long createSamplerSetLayout(int bindingCount, MemoryStack stack) {
        VkDescriptorSetLayoutBinding.Buffer bindings = VkDescriptorSetLayoutBinding.calloc(bindingCount, stack);
        for (int i = 0; i < bindingCount; i++) {
            bindings.get(i)
                    .binding(i)
                    .descriptorType(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .descriptorCount(1)
                    .stageFlags(VK10.VK_SHADER_STAGE_FRAGMENT_BIT);
        }
        VkDescriptorSetLayoutCreateInfo info = VkDescriptorSetLayoutCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_DESCRIPTOR_SET_LAYOUT_CREATE_INFO)
                .pBindings(bindings);
        LongBuffer pLayout = stack.mallocLong(1);
        checkVk(VK10.vkCreateDescriptorSetLayout(device, info, null, pLayout), "vkCreateDescriptorSetLayout(PT)");
        return pLayout.get(0);
    }

    private long createTracePipeline(long fragModule, long layout, boolean depthTest, boolean depthWrite, int cullMode) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPipelineShaderStageCreateInfo.Buffer stages = makeStages(rtVertShaderModule, fragModule, stack);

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

            return buildGraphicsPipeline(
                    stages, vertexInput, cullMode, depthTest, depthWrite,
                    VK10.VK_COMPARE_OP_LESS_OR_EQUAL, 4, layout, traceRenderPass, stack);
        }
    }

    private long createTemporalPipeline() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPipelineShaderStageCreateInfo.Buffer stages =
                    makeStages(postVertShaderModule, temporalFragShaderModule, stack);
            VkPipelineVertexInputStateCreateInfo emptyVertex = VkPipelineVertexInputStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VERTEX_INPUT_STATE_CREATE_INFO);
            return buildGraphicsPipeline(
                    stages, emptyVertex, VK10.VK_CULL_MODE_NONE, false, false,
                    VK10.VK_COMPARE_OP_ALWAYS, 3, temporalPipelineLayout, temporalRenderPass, stack);
        }
    }

    private long createAtrousPipeline() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPipelineShaderStageCreateInfo.Buffer stages =
                    makeStages(postVertShaderModule, atrousFragShaderModule, stack);
            VkPipelineVertexInputStateCreateInfo emptyVertex = VkPipelineVertexInputStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VERTEX_INPUT_STATE_CREATE_INFO);
            return buildGraphicsPipeline(
                    stages, emptyVertex, VK10.VK_CULL_MODE_NONE, false, false,
                    VK10.VK_COMPARE_OP_ALWAYS, 1, atrousPipelineLayout, denoiseRenderPass, stack);
        }
    }

    private long createDisplayPipeline(long renderPass) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkPipelineShaderStageCreateInfo.Buffer stages =
                    makeStages(postVertShaderModule, displayFragShaderModule, stack);
            VkPipelineVertexInputStateCreateInfo emptyVertex = VkPipelineVertexInputStateCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VERTEX_INPUT_STATE_CREATE_INFO);
            return buildGraphicsPipeline(
                    stages, emptyVertex, VK10.VK_CULL_MODE_NONE, true, true,
                    VK10.VK_COMPARE_OP_ALWAYS, 1, displayPipelineLayout, renderPass, stack);
        }
    }

    private VkPipelineShaderStageCreateInfo.Buffer makeStages(long vertModule, long fragModule, MemoryStack stack) {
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
        return stages;
    }

    private long buildGraphicsPipeline(
            VkPipelineShaderStageCreateInfo.Buffer stages,
            VkPipelineVertexInputStateCreateInfo vertexInput,
            int cullMode,
            boolean depthTest,
            boolean depthWrite,
            int depthCompareOp,
            int colorAttachmentCount,
            long layout,
            long renderPass,
            MemoryStack stack) {
        VkPipelineInputAssemblyStateCreateInfo ia = VkPipelineInputAssemblyStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_INPUT_ASSEMBLY_STATE_CREATE_INFO)
                .topology(VK10.VK_PRIMITIVE_TOPOLOGY_TRIANGLE_LIST)
                .primitiveRestartEnable(false);
        VkPipelineViewportStateCreateInfo vp = VkPipelineViewportStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_VIEWPORT_STATE_CREATE_INFO)
                .viewportCount(1)
                .scissorCount(1);
        VkPipelineRasterizationStateCreateInfo raster = VkPipelineRasterizationStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_RASTERIZATION_STATE_CREATE_INFO)
                .polygonMode(VK10.VK_POLYGON_MODE_FILL)
                .lineWidth(1.0f)
                .cullMode(cullMode)
                .frontFace(VK10.VK_FRONT_FACE_CLOCKWISE);
        VkPipelineMultisampleStateCreateInfo ms = VkPipelineMultisampleStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_MULTISAMPLE_STATE_CREATE_INFO)
                .rasterizationSamples(VK10.VK_SAMPLE_COUNT_1_BIT);
        VkPipelineDepthStencilStateCreateInfo ds = VkPipelineDepthStencilStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_DEPTH_STENCIL_STATE_CREATE_INFO)
                .depthTestEnable(depthTest)
                .depthWriteEnable(depthWrite)
                .depthCompareOp(depthCompareOp);

        VkPipelineColorBlendAttachmentState.Buffer blendAtts =
                VkPipelineColorBlendAttachmentState.calloc(colorAttachmentCount, stack);
        int allRgba = VK10.VK_COLOR_COMPONENT_R_BIT
                | VK10.VK_COLOR_COMPONENT_G_BIT
                | VK10.VK_COLOR_COMPONENT_B_BIT
                | VK10.VK_COLOR_COMPONENT_A_BIT;
        for (int i = 0; i < colorAttachmentCount; i++) {
            blendAtts.get(i).colorWriteMask(allRgba).blendEnable(false);
        }
        VkPipelineColorBlendStateCreateInfo cb = VkPipelineColorBlendStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_COLOR_BLEND_STATE_CREATE_INFO)
                .pAttachments(blendAtts);
        VkPipelineDynamicStateCreateInfo dyn = VkPipelineDynamicStateCreateInfo.calloc(stack)
                .sType(VK10.VK_STRUCTURE_TYPE_PIPELINE_DYNAMIC_STATE_CREATE_INFO)
                .pDynamicStates(stack.ints(VK10.VK_DYNAMIC_STATE_VIEWPORT, VK10.VK_DYNAMIC_STATE_SCISSOR));

        VkGraphicsPipelineCreateInfo.Buffer info = VkGraphicsPipelineCreateInfo.calloc(1, stack)
                .sType(VK10.VK_STRUCTURE_TYPE_GRAPHICS_PIPELINE_CREATE_INFO)
                .pStages(stages)
                .pVertexInputState(vertexInput)
                .pInputAssemblyState(ia)
                .pViewportState(vp)
                .pRasterizationState(raster)
                .pMultisampleState(ms)
                .pDepthStencilState(ds)
                .pColorBlendState(cb)
                .pDynamicState(dyn)
                .layout(layout)
                .renderPass(renderPass)
                .subpass(0);
        LongBuffer pPl = stack.mallocLong(1);
        checkVk(VK10.vkCreateGraphicsPipelines(device, VK10.VK_NULL_HANDLE, info, null, pPl),
                "vkCreateGraphicsPipelines(PT)");
        return pPl.get(0);
    }

    private TraceTarget createTraceTarget(int w, int h) {
        TraceTarget t = new TraceTarget();
        t.width = w;
        t.height = h;
        int colorUsage = VK10.VK_IMAGE_USAGE_COLOR_ATTACHMENT_BIT | VK10.VK_IMAGE_USAGE_SAMPLED_BIT;
        t.lighting = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.worldPos = createAttachment(w, h, VK10.VK_FORMAT_R32G32B32A32_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.normal = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.albedo = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.depth = createAttachment(w, h, depthFormat, VK10.VK_IMAGE_USAGE_DEPTH_STENCIL_ATTACHMENT_BIT, VK10.VK_IMAGE_ASPECT_DEPTH_BIT);
        t.framebuffer = createFramebuffer(traceRenderPass, w, h,
                t.lighting.view, t.worldPos.view, t.normal.view, t.albedo.view, t.depth.view);
        return t;
    }

    private HistoryTarget createHistoryTarget(int w, int h) {
        HistoryTarget t = new HistoryTarget();
        t.width = w;
        t.height = h;
        int colorUsage = VK10.VK_IMAGE_USAGE_COLOR_ATTACHMENT_BIT | VK10.VK_IMAGE_USAGE_SAMPLED_BIT;
        t.accumLighting = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.worldPos = createAttachment(w, h, VK10.VK_FORMAT_R32G32B32A32_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.normal = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.framebuffer = createFramebuffer(temporalRenderPass, w, h,
                t.accumLighting.view, t.worldPos.view, t.normal.view);
        return t;
    }

    private DenoiseTarget createDenoiseTarget(int w, int h) {
        DenoiseTarget t = new DenoiseTarget();
        t.width = w;
        t.height = h;
        int colorUsage = VK10.VK_IMAGE_USAGE_COLOR_ATTACHMENT_BIT | VK10.VK_IMAGE_USAGE_SAMPLED_BIT;
        t.filteredLighting = createAttachment(w, h, VK10.VK_FORMAT_R16G16B16A16_SFLOAT, colorUsage, VK10.VK_IMAGE_ASPECT_COLOR_BIT);
        t.framebuffer = createFramebuffer(denoiseRenderPass, w, h, t.filteredLighting.view);
        return t;
    }

    private void destroyTargets() {
        if (device == null) {
            return;
        }
        if (currTarget != null) {
            VK10.vkDestroyFramebuffer(device, currTarget.framebuffer, null);
            destroyAttachment(currTarget.lighting);
            destroyAttachment(currTarget.worldPos);
            destroyAttachment(currTarget.normal);
            destroyAttachment(currTarget.albedo);
            destroyAttachment(currTarget.depth);
            currTarget = null;
        }
        for (int i = 0; i < history.length; i++) {
            HistoryTarget h = history[i];
            if (h != null) {
                VK10.vkDestroyFramebuffer(device, h.framebuffer, null);
                destroyAttachment(h.accumLighting);
                destroyAttachment(h.worldPos);
                destroyAttachment(h.normal);
                history[i] = null;
            }
        }
        for (int i = 0; i < denoiseTargets.length; i++) {
            DenoiseTarget d = denoiseTargets[i];
            if (d != null) {
                VK10.vkDestroyFramebuffer(device, d.framebuffer, null);
                destroyAttachment(d.filteredLighting);
                denoiseTargets[i] = null;
            }
        }
    }

    private void updateTemporalDescriptorSet(long set, TraceTarget curr, HistoryTarget prev) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            // Note: worldPos (R32G32B32A32_SFLOAT) MUST use samplerNearest for Vulkan spec compliance.
            long[] views = {
                    curr.lighting.view, curr.worldPos.view, curr.normal.view,
                    prev.accumLighting.view, prev.worldPos.view, prev.normal.view
            };
            long[] samplers = {
                    samplerNearest, samplerNearest, samplerNearest,
                    samplerLinear, samplerNearest, samplerNearest
            };
            writeImageDescriptorSet(set, views, samplers, stack);
        }
    }

    private void updateAtrousDescriptorSet(long set, long inputLightingView, TraceTarget curr) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            long[] views = {
                    inputLightingView, curr.worldPos.view, curr.normal.view
            };
            long[] samplers = {
                    samplerNearest, samplerNearest, samplerNearest
            };
            writeImageDescriptorSet(set, views, samplers, stack);
        }
    }

    private void updateDisplayDescriptorSet(long set, long lightingView, TraceTarget curr) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            long[] views = {
                    lightingView, curr.worldPos.view, curr.normal.view, curr.albedo.view
            };
            long[] samplers = {
                    samplerNearest, samplerNearest, samplerNearest, samplerNearest
            };
            writeImageDescriptorSet(set, views, samplers, stack);
        }
    }

    private void writeImageDescriptorSet(long set, long[] views, long[] samplers, MemoryStack stack) {
        VkWriteDescriptorSet.Buffer writes = VkWriteDescriptorSet.calloc(views.length, stack);
        for (int i = 0; i < views.length; i++) {
            VkDescriptorImageInfo.Buffer imgInfo = VkDescriptorImageInfo.calloc(1, stack)
                    .imageLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL)
                    .imageView(views[i])
                    .sampler(samplers[i]);
            writes.get(i)
                    .sType(VK10.VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET)
                    .dstSet(set)
                    .dstBinding(i)
                    .descriptorCount(1)
                    .descriptorType(VK10.VK_DESCRIPTOR_TYPE_COMBINED_IMAGE_SAMPLER)
                    .pImageInfo(imgInfo);
        }
        VK10.vkUpdateDescriptorSets(device, writes, null);
    }

    private ImageAttachment createAttachment(int w, int h, int format, int usage, int aspectMask) {
        ImageAttachment att = new ImageAttachment();
        att.format = format;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageCreateInfo imgInfo = VkImageCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_CREATE_INFO)
                    .imageType(VK10.VK_IMAGE_TYPE_2D)
                    .mipLevels(1)
                    .arrayLayers(1)
                    .format(format)
                    .tiling(VK10.VK_IMAGE_TILING_OPTIMAL)
                    .initialLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .usage(usage)
                    .samples(VK10.VK_SAMPLE_COUNT_1_BIT)
                    .sharingMode(VK10.VK_SHARING_MODE_EXCLUSIVE);
            imgInfo.extent().set(w, h, 1);

            LongBuffer pImg = stack.mallocLong(1);
            checkVk(VK10.vkCreateImage(device, imgInfo, null, pImg), "vkCreateImage(PT)");
            att.image = pImg.get(0);

            VkMemoryRequirements req = VkMemoryRequirements.calloc(stack);
            VK10.vkGetImageMemoryRequirements(device, att.image, req);
            VkMemoryAllocateInfo alloc = VkMemoryAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO)
                    .allocationSize(req.size())
                    .memoryTypeIndex(findMemoryType(req.memoryTypeBits(), VK10.VK_MEMORY_PROPERTY_DEVICE_LOCAL_BIT, stack));
            LongBuffer pMem = stack.mallocLong(1);
            checkVk(VK10.vkAllocateMemory(device, alloc, null, pMem), "vkAllocateMemory(PT)");
            att.memory = pMem.get(0);
            checkVk(VK10.vkBindImageMemory(device, att.image, att.memory, 0), "vkBindImageMemory(PT)");

            VkImageViewCreateInfo viewInfo = VkImageViewCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_VIEW_CREATE_INFO)
                    .image(att.image)
                    .viewType(VK10.VK_IMAGE_VIEW_TYPE_2D)
                    .format(format);
            viewInfo.subresourceRange()
                    .aspectMask(aspectMask)
                    .baseMipLevel(0)
                    .levelCount(1)
                    .baseArrayLayer(0)
                    .layerCount(1);
            LongBuffer pView = stack.mallocLong(1);
            checkVk(VK10.vkCreateImageView(device, viewInfo, null, pView), "vkCreateImageView(PT)");
            att.view = pView.get(0);
        }
        return att;
    }

    private void destroyAttachment(ImageAttachment att) {
        if (att == null) {
            return;
        }
        if (att.view != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImageView(device, att.view, null);
        }
        if (att.image != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyImage(device, att.image, null);
        }
        if (att.memory != VK10.VK_NULL_HANDLE) {
            VK10.vkFreeMemory(device, att.memory, null);
        }
    }

    private long createFramebuffer(long renderPass, int w, int h, long... views) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkFramebufferCreateInfo fbInfo = VkFramebufferCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_FRAMEBUFFER_CREATE_INFO)
                    .renderPass(renderPass)
                    .pAttachments(stack.longs(views))
                    .width(w)
                    .height(h)
                    .layers(1);
            LongBuffer pFb = stack.mallocLong(1);
            checkVk(VK10.vkCreateFramebuffer(device, fbInfo, null, pFb), "vkCreateFramebuffer(PT)");
            return pFb.get(0);
        }
    }

    private void destroyPipeline(long pipeline) {
        if (device != null && pipeline != VK10.VK_NULL_HANDLE) {
            VK10.vkDestroyPipeline(device, pipeline, null);
        }
    }

    private void setViewportAndScissor(VkCommandBuffer cmd, int x, int y, int w, int h, MemoryStack stack) {
        VkViewport.Buffer vp = VkViewport.calloc(1, stack)
                .x(x).y(y).width(w).height(h).minDepth(0.0f).maxDepth(1.0f);
        VK10.vkCmdSetViewport(cmd, 0, vp);
        VkRect2D.Buffer scissor = VkRect2D.calloc(1, stack);
        scissor.offset().set(x, y);
        scissor.extent().set(w, h);
        VK10.vkCmdSetScissor(cmd, 0, scissor);
    }

    private void transitionToShaderRead(VkCommandBuffer cmd, long image) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkImageMemoryBarrier.Buffer barrier = VkImageMemoryBarrier.calloc(1, stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_IMAGE_MEMORY_BARRIER)
                    .oldLayout(VK10.VK_IMAGE_LAYOUT_UNDEFINED)
                    .newLayout(VK10.VK_IMAGE_LAYOUT_SHADER_READ_ONLY_OPTIMAL)
                    .srcQueueFamilyIndex(VK10.VK_QUEUE_FAMILY_IGNORED)
                    .dstQueueFamilyIndex(VK10.VK_QUEUE_FAMILY_IGNORED)
                    .image(image)
                    .srcAccessMask(0)
                    .dstAccessMask(VK10.VK_ACCESS_SHADER_READ_BIT);
            barrier.subresourceRange()
                    .aspectMask(VK10.VK_IMAGE_ASPECT_COLOR_BIT)
                    .baseMipLevel(0)
                    .levelCount(1)
                    .baseArrayLayer(0)
                    .layerCount(1);
            VK10.vkCmdPipelineBarrier(cmd,
                    VK10.VK_PIPELINE_STAGE_TOP_OF_PIPE_BIT,
                    VK10.VK_PIPELINE_STAGE_FRAGMENT_SHADER_BIT,
                    0, null, null, barrier);
        }
    }

    private VkCommandBuffer beginSingleTimeCommands() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkCommandBufferAllocateInfo alloc = VkCommandBufferAllocateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_ALLOCATE_INFO)
                    .commandPool(commandPool)
                    .level(VK10.VK_COMMAND_BUFFER_LEVEL_PRIMARY)
                    .commandBufferCount(1);
            PointerBuffer pCmd = stack.mallocPointer(1);
            checkVk(VK10.vkAllocateCommandBuffers(device, alloc, pCmd), "vkAllocateCommandBuffers(PT oneshot)");
            VkCommandBuffer cmd = new VkCommandBuffer(pCmd.get(0), device);
            VkCommandBufferBeginInfo begin = VkCommandBufferBeginInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_COMMAND_BUFFER_BEGIN_INFO)
                    .flags(VK10.VK_COMMAND_BUFFER_USAGE_ONE_TIME_SUBMIT_BIT);
            checkVk(VK10.vkBeginCommandBuffer(cmd, begin), "vkBeginCommandBuffer(PT oneshot)");
            return cmd;
        }
    }

    private void endSingleTimeCommands(VkCommandBuffer cmd) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            checkVk(VK10.vkEndCommandBuffer(cmd), "vkEndCommandBuffer(PT oneshot)");
            VkSubmitInfo submit = VkSubmitInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SUBMIT_INFO)
                    .pCommandBuffers(stack.pointers(cmd));
            checkVk(VK10.vkQueueSubmit(graphicsQueue, submit, VK10.VK_NULL_HANDLE), "vkQueueSubmit(PT oneshot)");
            checkVk(VK10.vkQueueWaitIdle(graphicsQueue), "vkQueueWaitIdle(PT oneshot)");
            VK10.vkFreeCommandBuffers(device, commandPool, cmd);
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
        throw new IllegalStateException("Failed to find suitable Vulkan memory type for PT attachment");
    }

    private static void checkVk(int result, String op) {
        if (result != VK10.VK_SUCCESS) {
            throw new IllegalStateException("Vulkan PT call failed: " + op + " (code=" + result + ")");
        }
    }
}
