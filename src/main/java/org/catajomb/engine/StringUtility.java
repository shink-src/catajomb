package org.catajomb.engine;

public final class StringUtility {
    private static final String HEX_CHARS = "0123456789ABCDEF";

    private StringUtility() {
    }

    public static String intToHexadecimal(long number) {
        long n = number & 0xFFFFFFFFL;
        if (n == 0) {
            return "0x0";
        }
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.insert(0, HEX_CHARS.charAt((int) (n % 16)));
            n /= 16;
        }
        return "0x" + sb;
    }
}
