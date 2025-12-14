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
    //Internal stoage: list of notes stored in memory
    private List<String> notes;
    
    public NotesManager(List<String> initialNotes) {
        //if list is null, start with an empty list (instead of crashing)
        this.notes = (initialNotes != null) ? initialNotes : new ArrayList<>();
    }
    
    public void addNotes(String content) {
        if (content != null && !content.trim().isEmpty()) {
            this.notes.add(content.trim());
        }
    }

    public List<String> getNote() {
        return this.notes;
    }
    
    public boolean deleteNote(int userIndex) {
        //Index conversion: 1 (user view) -> 0 (list index)
        int actualIndex = userIndex - 1;
        //Validation: check if index is within list bounds
        if (actualIndex >= 0 && actualIndex < this.notes.size()) {
            //Delete
            this.notes.remove(actualIndex);
            return true;
        } else {
            //Delete failed, because invalid index
            return false;
        }
    }
}
