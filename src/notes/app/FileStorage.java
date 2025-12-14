package notes.app;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    private final Path baseDir;

    public FileStorage(String baseDirName) {
        this.baseDir = Paths.get(baseDirName);
    }

    public List<String> load(String collection) {
        ensureBaseDir();

        Path file = resolveFile(collection);

        if (!Files.exists(file)) {
            try {
                Files.createFile(file);
            } catch (IOException e) {
                System.out.println("Error: Could not create collection file: " + e.getMessage());
                return new ArrayList<>();
            }
        }

        try {
            return new ArrayList<>(Files.readAllLines(file, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("Error: Could not read collection file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(String collection, List<String> notes) {
        ensureBaseDir();

        Path file = resolveFile(collection);

        try {
            Files.write(
                    file,
                    notes,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error: Could not save collection file: " + e.getMessage());
        }
    }

    private void ensureBaseDir() {
        if (!Files.exists(baseDir)) {
            try {
                Files.createDirectories(baseDir);
            } catch (IOException e) {
                System.out.println("Error: Could not create base directory: " + e.getMessage());
            }
        }
    }

    private Path resolveFile(String collection) {
        String safe = sanitize(collection);
        return baseDir.resolve(safe + ".txt");
    }

    private String sanitize(String name) {
        if (name == null || name.isBlank())
            return "default";
        return name.trim().replaceAll("[^a-zA-Z0-9_-]", "_").toLowerCase();
    }
}