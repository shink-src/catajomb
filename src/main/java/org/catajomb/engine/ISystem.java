package org.catajomb.engine;

import java.nio.file.Path;
import java.util.List;

/**
 * Abstract interface toward OS-dependent filesystem and system metadata functionality.
 */
public interface ISystem {
    Path getConfigurationFilePath();

    Path getSavedGamesPath();

    void getSavedGameNamesFromFolder(Path path, List<String> filesFound);

    boolean createPath(Path path);

    String getOSVersion();

    boolean isBuiltIn64Bit();
}
