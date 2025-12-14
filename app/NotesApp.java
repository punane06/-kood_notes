//NotesApp class ask user about the possible actions, print notes, proceed with editing notes or deleting notes,
package notes.app;

import java.util.List;
import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;

public class NotesApp {

    public static void userInterface(String inputCollection) {
        NotesManager nm = new NotesManager(null);
        int choice;
        // String action = "nothing";
        Scanner input = new Scanner(System.in);
        System.out.println("\nWelcome to the Notes Tool!\n");
        System.out.println("\nCollection: " + inputCollection);
        System.out.println("\nSelect operation:");
        do {
            System.out.println("\n1. Show notes");
            System.out.println("2. Add a note");
            System.out.println("3. Delete a note");
            System.out.println("4. Exit");
            System.out.print("$> ");

            while (!input.hasNextInt()) {
                System.out.print("Try a number from the list above\n$> ");
                input.next(); // clear bad input
                continue;
            }

            choice = input.nextInt();
            input.nextLine();
            // if (input != null) // close scanner
            // input.close();

            if (choice < 1 || choice > 4) {
                System.out.println("\nThe selection only has 4 options, try on of these:");
                // input.next(); // clear input
                continue;
            }

            if (choice != 4) {

                switch (choice) {
                    case 1: // Show notes - get notes from NoteManager and print out List
                        System.out.println(nm.getNote());
                        // action = "Show notes inside: ";
                        break;
                    case 2: // Add a note - get note input from user and use NoteManager to write it to
                            // memory
                        System.out.print("Enter the note:\n$> ");
                        String note = input.nextLine();
                        nm.addNotes(note);
                        System.out.println("\"" + note + "\"" + " added to: " + inputCollection);
                        break;
                    case 3:
                        System.out.println("Enter the number of the note to remove or 0 to cancel:");
                        if (input.nextInt() == 0) {
                            break;
                        }
                        if (input.hasNextInt()) {
                            nm.deleteNote(input.nextInt());
                            break;
                        }

                        // action = "Delete note from: ";
                        break;
                    default:
                        break;
                }

            }

            if (choice == 4) {
                System.out.println("\n Bye!\n");
            }

        } while (choice != 4);

        if (input != null) // close scanner
            input.close();
    }

    /*
     * public static List<String> getNotes() {
     * NotesManager nm = new NotesManager(null);
     * List<String> notes = nm.getNote();
     * return notes;
     * }
     */

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide input for NotesApp.");
            return;
        }
        String inputValue = args[0];
        userInterface(inputValue);
    }
}
