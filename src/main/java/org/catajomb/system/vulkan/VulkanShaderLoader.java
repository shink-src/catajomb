package org.catajomb.system.vulkan;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkShaderModuleCreateInfo;

/**
 * Loads precompiled SPIR-V shaders from classpath resources and creates Vulkan shader modules.
 */
public final class VulkanShaderLoader {
    public static final int SPIRV_MAGIC_LE = 0x07230203;

    private VulkanShaderLoader() {
    }

    public static byte[] loadSpirvResource(String resourcePath) {
        ClassLoader cl = VulkanShaderLoader.class.getClassLoader();
        try (InputStream in = cl.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalStateException("Missing SPIR-V shader resource: " + resourcePath);
            }
            byte[] bytes = in.readAllBytes();
            if (bytes.length < 20 || (bytes.length % 4) != 0) {
                throw new IllegalStateException("Invalid SPIR-V size (" + bytes.length + "): " + resourcePath);
            }
            int magic = (bytes[0] & 0xFF)
                    | ((bytes[1] & 0xFF) << 8)
                    | ((bytes[2] & 0xFF) << 16)
                    | ((bytes[3] & 0xFF) << 24);
            if (magic != SPIRV_MAGIC_LE) {
                throw new IllegalStateException(
                        "Invalid SPIR-V magic header in " + resourcePath + ": 0x" + Integer.toHexString(magic));
            }
            return bytes;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read SPIR-V resource: " + resourcePath, e);
        }
    }

    public static long createShaderModule(VkDevice device, byte[] spirv) {
        ByteBuffer code = MemoryUtil.memAlloc(spirv.length);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            code.put(spirv).flip();
            VkShaderModuleCreateInfo createInfo = VkShaderModuleCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_SHADER_MODULE_CREATE_INFO)
                    .pCode(code);
            LongBuffer pModule = stack.mallocLong(1);
            int err = VK10.vkCreateShaderModule(device, createInfo, null, pModule);
            if (err != VK10.VK_SUCCESS) {
                throw new IllegalStateException("vkCreateShaderModule failed: " + err);
            }
            return pModule.get(0);
        } finally {
            MemoryUtil.memFree(code);
        }
    }
}
