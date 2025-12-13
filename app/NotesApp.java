package notes.app;

import java.util.Scanner;

public class NotesApp {

    public static void userInterface(String inputCollection) {

        int choice;
        String action = "nothing";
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

            while (true) {
                int inputValue = input.nextInt();
                if (!input.hasNextInt()) {
                    System.out.print("Try a number from the list above\n$> ");
                    input.next(); // clear bad input
                    continue;
                }

                if (inputValue > 4) {
                    System.out.print("Then selection only has 4 options, try on of them\n$> ");
                    input.next(); // clear input
                    // continue;
                }
                break;
            }

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    action = "Show notes inside: ";
                    break;
                case 2:
                    action = "Add note to: ";
                    break;
                case 3:
                    action = "Delete note from: ";
                default:
                    break;
            }
            System.out.println("\nYou have selected: " + choice + "\n\n" + action + "\"" + inputCollection + "\"\n\n"); // notify
                                                                                                                        // test

            System.out.println("Here I would need to call a method NotesManager., with parameters:(String) \""
                    + inputCollection + "\"" + " and: (integer) \"" + choice + "\"");

            System.out.println(
                    "What the NotesManager returned or printed: \n\n\n          text        \n          here        \n\n");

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
