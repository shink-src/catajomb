package org.catajomb.engine;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Parses world location names from a decompressed EGAGRAPH text chunk.
 */
public class LevelLocationNames {
    private static final String UNNAMED_LOCATION = "";

    private record LocationName(String name, boolean borderShouldFlash) {
    }

    private final List<LocationName> locationNames = new ArrayList<>();

    public LevelLocationNames(FileChunk decompressedChunk) {
        if (decompressedChunk == null) {
            return;
        }
        byte[] bytes = decompressedChunk.getChunk();
        int charIndex = 0;
        int startOfName = 0;
        while (charIndex < bytes.length) {
            char currentChar = (char) (bytes[charIndex] & 0xFF);
            if (currentChar == '\r') {
                boolean borderShouldFlash = false;
                if (startOfName < bytes.length && (bytes[startOfName] & 0xFF) == '@') {
                    borderShouldFlash = true;
                    startOfName++;
                }
                int nameLength = charIndex - startOfName;
                if (nameLength > 0) {
                    String name = new String(bytes, startOfName, nameLength, StandardCharsets.ISO_8859_1);
                    locationNames.add(new LocationName(name, borderShouldFlash));
                } else {
                    locationNames.add(new LocationName(UNNAMED_LOCATION, borderShouldFlash));
                }
                startOfName = charIndex + 2;
            }
            charIndex++;
        }
    }

    public String getLocationName(int index) {
        if (index >= 0 && index < locationNames.size()) {
            return locationNames.get(index).name();
        }
        return UNNAMED_LOCATION;
    }

    public boolean borderShouldFlash(int index) {
        if (index >= 0 && index < locationNames.size()) {
            return locationNames.get(index).borderShouldFlash();
        }
        return false;
    }
}
