/*main meetod. Tegeleb ainult:
1. CLI argumentide arvu kontrolliga.
2. -h/--help lipu haldusega.
3. Usage (abiteksti) kuvamisega.
4. Rakenduse loogika käivitamisega (NotesApp.run()). */
package notes.app;

public class Notes {
    public static void main(String[] args) {
        if (args.length == 0 || args[0].equals("-h") || args[0].equals("--help")) {
            printHelp();
            return;
        }
        if (args.length > 1) {
            System.out.println(
                    "Please select 1 Collection to edit\nThis must be a single string! \n Tip: try -h for more info\n");
            return;
        }
        String input = args[0];

        System.out.println("\nYou wish to edit note: " + input);
        // FileEditor.fileEditor(filename);
        NotesApp.userInterface(input); // User Interface
    }

    private static void printHelp() {
        System.out.println("Usage: java Notes.java [COLLECTION]\n");
        System.out.println("This tool allows users to manage short single-line notes within a collection.\n");
        System.out.println("Options:");
        System.out.println("-h, --help      Show this help message and exit");
        System.out.println("[COLLECTION]    The name of the collection to manage");
    }
}
