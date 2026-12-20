package org.catajomb.system;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import org.catajomb.engine.ISystem;

/**
 * OS-dependent filesystem and platform metadata implementation.
 */
public class SystemJava implements ISystem {
    private final Path configurationFile;
    private Path customizedSavedGamesPath = null;

    public SystemJava() {
        this.configurationFile = findConfigurationFile();
    }

    @Override
    public Path getConfigurationFilePath() {
        return configurationFile;
    }

    @Override
    public Path getSavedGamesPath() {
        return (customizedSavedGamesPath != null) ? customizedSavedGamesPath : configurationFile;
    }

    public void setCustomizedSavedGamesPath(Path customPath) {
        this.customizedSavedGamesPath = customPath;
    }

    @Override
    public void getSavedGameNamesFromFolder(Path path, List<String> filesFound) {
        filesFound.clear();
        if (path == null || !Files.isDirectory(path)) {
            return;
        }
        try (Stream<Path> stream = Files.list(path)) {
            stream.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().equalsIgnoreCase("*.sav")
                            || p.getFileName().toString().toLowerCase().endsWith(".sav"))
                    .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                    .forEach(p -> {
                        String fileName = p.getFileName().toString();
                        int dot = fileName.lastIndexOf('.');
                        filesFound.add(dot >= 0 ? fileName.substring(0, dot) : fileName);
                    });
        } catch (IOException ignored) {
        }
    }

    @Override
    public boolean createPath(Path path) {
        if (path == null) {
            return false;
        }
        if (Files.exists(path)) {
            return true;
        }
        try {
            Files.createDirectories(path);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public String getOSVersion() {
        String osName = System.getProperty("os.name", "Unknown OS");
        String osVersion = System.getProperty("os.version", "");
        String arch = isBuiltIn64Bit() ? "64 bit" : "32 bit";
        return osName + (osVersion.isEmpty() ? "" : " " + osVersion) + " (" + arch + ")";
    }

    @Override
    public boolean isBuiltIn64Bit() {
        String arch = System.getProperty("os.arch", "");
        String dataModel = System.getProperty("sun.arch.data.model", "");
        return arch.contains("64") || "64".equals(dataModel);
    }

    public void getSubFolders(Path selectedFolder, List<Path> subFolders) {
        subFolders.clear();
        Path workFolder = selectedFolder;

        if (workFolder == null || workFolder.toString().isEmpty()) {
            String os = System.getProperty("os.name", "").toLowerCase();
            if (os.contains("win")) {
                for (Path root : FileSystems.getDefault().getRootDirectories()) {
                    subFolders.add(root);
                }
                return;
            }
            String home = System.getProperty("user.home");
            workFolder = (home != null && !home.isEmpty())
                    ? Path.of(home)
                    : Path.of("").toAbsolutePath();
        }

        subFolders.add(Path.of(".."));
        if (Files.isDirectory(workFolder)) {
            try (Stream<Path> stream = Files.list(workFolder)) {
                stream.filter(SystemJava::isFolderAccessible)
                        .sorted(Comparator.comparing(p -> p.getFileName().toString().toLowerCase()))
                        .forEach(subFolders::add);
            } catch (IOException ignored) {
            }
        }
    }

    private static boolean isFolderAccessible(Path entry) {
        if (!Files.isDirectory(entry) || !Files.isReadable(entry)) {
            return false;
        }
        try (Stream<Path> probe = Files.list(entry)) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static Path findConfigurationFile() {
        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win")) {
            String appData = System.getenv("APPDATA");
            if (appData != null && !appData.isEmpty()) {
                return Path.of(appData, "Catajomb");
            }
        } else if (os.contains("mac")) {
            String home = System.getProperty("user.home", "");
            return Path.of(home, "Library", "Application Support", "Catajomb");
        }
        String home = System.getProperty("user.home", "");
        return Path.of(home, ".config", "Catajomb");
    }
}
