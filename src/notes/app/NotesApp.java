//NotesApp class ask user about the possible actions, print notes, proceed with editing notes or deleting notes,
package notes.app;

import java.util.List;
import java.util.Scanner;

public class NotesApp {

    public static void userInterface(String inputCollection) {

        FileStorage storage = new FileStorage("Collections"); // If folder doesn't exist, create
        List<String> initialNotes = storage.load(inputCollection); // Load notes from file (or empty list if file
                                                                   // doesn't exist)
        NotesManager nm = new NotesManager(initialNotes); // Get the initial notes

        int choice;
        Scanner input = new Scanner(System.in); // Get input
        System.out.println("\nWelcome to the Notes Tool!\n"); // Welcome, start
        System.out.println("\nCollection: " + formatCollectionName(inputCollection));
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
                        printNotes(nm);
                        // action = "Show notes inside: ";
                        break;
                    case 2: // Add a note - get note input from user and use NoteManager to write it to
                            // memory
                        System.out.print("\nEnter the note:\n$> ");
                        String note = input.nextLine();
                        nm.addNotes(note);
                        storage.save(inputCollection, nm.getNote());
                        System.out.println("\n\"" + note + "\"" + " added to: " + formatCollectionName(inputCollection));
                        break;
                    case 3:
                        printNotes(nm); // Number to delete, cancel, check input
                        // System.out.print("\nEnter note number to delete or 0 to cancel:\n$> ");
                        int index = -1;

                        while (true) {
                            System.out.print("\nEnter note number to delete or 0 to cancel:\n$> ");
                            String line = input.nextLine(); // read user input

                            if (line.matches("\\d+")) { // simple check: contains only digits
                                index = Integer.parseInt(line);
                                break; // valid number, exit loop
                            } else {
                                System.out.println("\nInvalid input. Please enter a number.\nnotes:");
                                printNotes(nm);
                            }
                        }
                        if (index == 0) {
                            System.out.println("\nCancelled.");
                        } else {
                            String deletedNote = nm.deleteNote(index);
                            if (deletedNote != null) {
                                storage.save(inputCollection, nm.getNote()); // after deleting, save file
                                System.out.println("\n\"" + deletedNote + "\" deleted from " + formatCollectionName(inputCollection));
                            } else {
                                System.out.println("\nInvalid note number.");
                            }
                        }
                        break;

                    case 4:
                        storage.save(inputCollection, nm.getNote()); // save on exit
                        System.out.println("\nBye!\n");
                        break;

                    default:
                        break;
                }

            }

        } while (choice != 4);

        if (input != null) // close scanner
            input.close();
    }

    private static String formatCollectionName(String name) {
        if (name == null || name.isEmpty()) {
            return "";
        }
        String[] words = name.replace("_", " ").replace("-", " ").split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                formattedName.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
            }
        }
        return formattedName.toString().trim();
    }

    private static void printNotes(NotesManager nm) {
        List<String> notes = nm.getNote();
        System.out.println("\n-----");

        if (notes.isEmpty()) {
            System.out.println("\n(no notes)");
            return;
        }
        for (int i = 0; i < notes.size(); i++) {
            System.out.printf("%03d - %s%n", i + 1, notes.get(i));
        }
        System.out.println("-----");

    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide input for NotesApp.");
            return;
        }
        String inputValue = args[0];
        userInterface(inputValue);
    }
}
