package notes.app;

import java.util.Scanner;

public class NotesApp {

    public static void userInterface(String inputCollection) {

        int choice;
        String action = "";
        Scanner input = new Scanner(System.in);
        System.out.println("\nWelcome to the Notes Tool!\n");
        System.out.println("\nCollection: " + inputCollection);
        System.out.println("\nSelect operation: \n");
        do {
            System.out.println("1. Show notes");
            System.out.println("2. Add a note");
            System.out.println("3. Delete a note");
            System.out.println("4. Exit");
            System.out.print("$> ");

            while (!input.hasNextInt()) {
                System.out.print("Try a number: ");
                input.next(); // clear bad input
            }

            choice = input.nextInt();
            System.out.println("Processing choice " + choice + "\n\n" + action + "\"" + inputCollection + "\""); // notify
                                                                                                                 // (temporarily)
                                                                                                                 // about
                                                                                                                 // the
                                                                                                                 // next
                                                                                                                 // action

            switch (choice) {
                case 1:
                    action = "Show note: ";
                    break;
                case 2:
                    action = "Add note: ";
                    break;
                case 3:
                    action = "Delete note: ";
                default:
                    break;
            }

        } while (choice != 4);

        if (input != null) // close scanner
            input.close();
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
