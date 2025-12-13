package notes;

import notes.Collection;
import notes.Controller;
import notes.Notes;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private static final String SEPARATOR = "────────────────────────────────────────";
    private static final String EXIT_COMMAND = "4";

    private final Scanner scanner;

    public ConsoleUI(Scanner scanner, Controller controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public void run() {
        printWelcome();

        while (true) {
            String operation = selectOperation();
            if (operation == null) {
                break;
            }

            String result;

            switch (operation) {
                case "1":
                    result = controller.showNotes();
                    break;

                case "2":
                    System.out.print("Enter the note: ");
                    String noteText = scanner.nextLine();
                    result = controller.addNote(noteText);
                    System.out.println();
                    System.out.println(result);
                    break;

                case "3":
                    // Step 1: show notes first
                    String notesList = controller.showNotes();
                    System.out.println("\nEnter the number of the note to remove or 0 to cancel:");
                    System.out.println(notesList);

                    // Step 2: read input
                    System.out.print("You have selected: ");
                    String deleteInput = scanner.nextLine().trim();

                    // Step 3: cancel
                    if (deleteInput.equals("0")) {
                        result = "Deleting has been cancelled.";
                        break;
                    }

                    // Step 4: parse number (supports 003 etc.)
                    try {
                        int noteNumber = Integer.parseInt(deleteInput);
                        result = controller.deleteNote(noteNumber);
                    } catch (NumberFormatException e) {
                        result = "Invalid note number.";
                    }
                    break;

                default:
                    result = "Unknown operation.";
            }

            printResult(result);
        }

        printGoodbye();
    }

    private void printWelcome() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  NOTES TOOL");
        System.out.println(SEPARATOR);
        System.out.println("Welcome to the Notes Tool!\n");
    }

    private void printGoodbye() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("Thank you for using the Notes Tool! Goodbye!");
        System.out.println(SEPARATOR + "\n");
    }

    private String selectOperation() {
        System.out.println("\nSelect operation:");
        System.out.println("  1. Show notes");
        System.out.println("  2. Add a note");
        System.out.println("  3. Delete a note");
        System.out.println("  4. Exit");

        while (true) {
            System.out.print("\nYou have selected: ");
            String input = scanner.nextLine().trim();

            if (input.equals(EXIT_COMMAND)) {
                return null;
            }

            if (input.equals("3")) {
                // return input;
                continue;
            }

            if (input.equals("1") || input.equals("2") || input.equals("3")) {
                return input;
            }

            System.out.println("Incorrect operation! Please select 1, 2, 3, or select 4 to exit.");
        }
    }

    private void printResult(String result) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(result);
        System.out.println(SEPARATOR);
    }

}