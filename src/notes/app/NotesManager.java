package notes.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles and manages the internal list of single-line notes in memory.
 * This class is the core logic component responsible for the basic lifecycle 
 * of notes: adding, deleting, and providing the list for display or persistence.
 * It also abstracts away details like 1-based indexing used by the CLI user.
 */
public class NotesManager {
    //Internal stoage: list of notes stored in memory
    private final List<String> notes;
    
    /**
     * Initializes a new NotesManager instance.
     * If the provided initial list is {@code null}, an empty {@code ArrayList} 
     * is created to prevent NullPointerExceptions.
     *
     * @param initialNotes The initial list of notes, typically loaded 
     * from a persistent storage mechanism.
     */
    public NotesManager(List<String> initialNotes) {
        //if list is null, start with an empty list (instead of crashing)
        this.notes = (initialNotes != null) ? initialNotes : new ArrayList<>();
    }
    
    /**
     * Adds a new note content to the internal list.
     * The note is only added if the content is not {@code null} and not empty 
     * after trimming whitespace.
     *
     * @param content The text content of the new single-line note.
     */
    public void addNotes(String content) {
        if (content != null && !content.trim().isEmpty()) {
            this.notes.add(content.trim());
        }
    }

    /**
     * Returns the internal list of all currently managed notes.
     * *Note: Returns a direct reference to the internal list, allowing external 
     * modification if not handled carefully.*
     * * @return A {@code List<String>} containing all notes.
     */
    public List<String> getNote() {
        return this.notes;
    }
    
    /**
     * Deletes a note from the list based on the user-provided 1-based index.
     * The method performs index conversion (1-based to 0-based) and boundary 
     * checking before attempting deletion.
     *
     * @param userIndex The index of the note to delete, as seen by the user (1, 2, 3, ...).
     * @return {@code true} if the note was successfully deleted (index was valid);
     * {@code false} if deletion failed (index was out of bounds).
     */
    public String deleteNote(int userIndex) {
        //Index conversion: 1 (user view) -> 0 (list index)
        int actualIndex = userIndex - 1;
        //Validation: check if index is within list bounds
        if (actualIndex >= 0 && actualIndex < this.notes.size()) {
            //Delete and return the deleted note's content
            return this.notes.remove(actualIndex);
        } else {
            //Delete failed, because invalid index
            return null;
        }
    }
}
