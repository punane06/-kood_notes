package notes;

public class Main {
    public void main(String[] args) {
        String filename = "";
        if (args.length > 0) {
            for (String val : args) {
                filename = val;
                System.out.println(filename);
            }
        }

        // FileEditor.fileEditor(filename);
        NotesCLI.userInterface(); // User Interface
    }
}
