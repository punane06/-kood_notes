/*main meetod. Tegeleb ainult:
1. CLI argumentide arvu kontrolliga.
2. -h/--help lipu haldusega.
3. Usage (abiteksti) kuvamisega.
4. Rakenduse loogika käivitamisega (NotesApp.run()). */
package notes.app;

public class Notes {
    public static void main(String[] args) {
        if (args.length > 0) {

        }
        String filename = args[0];
        System.out.println("File name: " + filename);
        // FileEditor.fileEditor(filename);
        NotesApp.userInterface(); // User Interface

    }
}
