package notes.app;

import java.util.ArrayList;
import java.util.List;

/*
 * Hoiab ja haldab märkmete sisemist listi (List<String>). Tegeleb:
 * 1. Märkmete lisamisega.
 * 2. Märkmete kustutamisega indeksi järgi.
 * 3. Märkmete listi pakkumisega (getNotes()).
 */

// Todo - Tõlked lõpus kõik inglise keelseks, kogu projektis

public class NotesManager {
    
    private List<String> notes;
    
    public NotesManaged(List<String> initialNotes) {
        this.notes = (initialNotes != null) ? initialNotes : new ArrayList<>();
    }
    
    public void addNotes(String content) {
        if (content != null && !content.trim().isEmpty()) {
            this.notes.add(content.trim());
        }
    }

    public List<String> getNotes() {
        return this.notes;
    }
    
    public boolean deleteNote(int usedIndex) {
        int actualIndex = userIndex - 1;

        if (actualIndex >= 0 && actualIndex < this.notes.size()) {
            this.notes.remove(actualIndex);
            return true;
        } else {
            return false;
        }
    }
}
