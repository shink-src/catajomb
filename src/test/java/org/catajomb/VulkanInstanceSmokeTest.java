package org.catajomb;

import java.nio.IntBuffer;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VK11;
import org.lwjgl.vulkan.VkApplicationInfo;
import org.lwjgl.vulkan.VkInstance;
import org.lwjgl.vulkan.VkInstanceCreateInfo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VulkanInstanceSmokeTest {
    @Test
    void canCreateHeadlessVulkanInstanceAndEnumerateDevices() {
        org.lwjgl.system.Configuration.STACK_SIZE.set(512);
        VkInstance instance = null;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            VkApplicationInfo appInfo = VkApplicationInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_APPLICATION_INFO)
                    .pApplicationName(stack.UTF8("Catajomb-Test"))
                    .applicationVersion(VK10.VK_MAKE_VERSION(0, 5, 7))
                    .apiVersion(VK11.VK_API_VERSION_1_1);
            VkInstanceCreateInfo createInfo = VkInstanceCreateInfo.calloc(stack)
                    .sType(VK10.VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO)
                    .pApplicationInfo(appInfo);

            PointerBuffer pInstance = stack.mallocPointer(1);
            int res;
            try {
                res = VK10.vkCreateInstance(createInfo, null, pInstance);
            } catch (UnsatisfiedLinkError | IllegalStateException e) {
                Assumptions.assumeTrue(false, "Vulkan loader unavailable: " + e.getMessage());
                return;
            }
            Assumptions.assumeTrue(res == VK10.VK_SUCCESS, "vkCreateInstance returned " + res);
            instance = new VkInstance(pInstance.get(0), createInfo);

            IntBuffer count = stack.mallocInt(1);
            int enumRes = VK10.vkEnumeratePhysicalDevices(instance, count, null);
            assertEquals(VK10.VK_SUCCESS, enumRes);
            assertTrue(count.get(0) >= 0);
        } finally {
            if (instance != null) {
                VK10.vkDestroyInstance(instance, null);
            }
        }
    }
}
