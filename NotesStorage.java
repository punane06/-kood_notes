import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class NotesStorage {

    private final Path baseDir;

    public NotesStorage(String baseDirName) {
        this.baseDir = Paths.get(baseDirName);
    }

    public List<String> load(String collection) {
        ensureBaseDir();
        Path file = resolveFile(collection);

        if (!Files.exists(file)) {
            try {
                Files.createFile(file);
            } catch (IOException e) {
                System.out.println("Error: Could not create collection file.");
                return new ArrayList<>();
            }
        }

        try {
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Error: Could not read collection file.");
            return new ArrayList<>();
        }
    }

    public void save(String collection, List<String> notes) {
        ensureBaseDir();
        Path file = resolveFile(collection);

        try {
            Files.write(file, notes, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error: Could not save collection file.");
        }
    }

    private void ensureBaseDir() {
        if (!Files.exists(baseDir)) {
            try {
                Files.createDirectories(baseDir);
            } catch (IOException e) {
                System.out.println("Error: Could not create base directory.");
            }
        }
    }

    private Path resolveFile(String collection) {
        String safe = collection.replaceAll("[^a-zA-Z0-9_-]", "_").toLowerCase();
        return baseDir.resolve(safe + ".txt");
    }
}
