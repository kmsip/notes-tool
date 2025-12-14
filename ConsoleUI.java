package notes;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class ConsoleUI {

    private static final String SEPARATOR = "────────────────────────────────────────";
    private static final Set<String> EXIT_COMMANDS = Set.of("4", "exit");
    private static final Set<String> RESERVED_NAMES = Set.of("-h", "--help", "exit");

    private final Scanner scanner;
    private final Controller controller;

    public ConsoleUI(Scanner scanner, Controller controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public void run() {
        printWelcome();
        selectCollection();

        while (true) {
            String operation = selectOperation();
            if (operation == null) {
                break; // Exit program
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

    private void selectCollection() {
        while (true) {
            List<String> collections = controller.listCollections();

            System.out.println("\nAvailable collections:");
            if (collections.isEmpty()) {
                System.out.println("(none)");
            } else {
                for (int i = 0; i < collections.size(); i++) {
                    System.out.printf("%03d - %s%n", i + 1, collections.get(i));
                }
            }

            System.out.println("\nSelect a number or type a new collection name:");
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            // Exit immediately
            if (EXIT_COMMANDS.contains(input.toLowerCase())) {
                System.out.println("Exiting program.");
                System.exit(0);
            }

            // Check if input is a number for existing collections
            try {
                int choice = Integer.parseInt(input);
                if (controller.loadCollectionByIndex(choice)) {
                    break;
                } else {
                    System.out.println("Invalid collection number.");
                    continue;
                }
            } catch (NumberFormatException ignored) {
            }

            // Input is not a number → treat as new collection name
            if (RESERVED_NAMES.contains(input) || input.isEmpty()) {
                System.out.println("Invalid collection name. Cannot use '-h', '--help', 'exit', or empty names.");
                continue;
            }

            controller.loadCollectionByName(input);
            break;
        }

        System.out.println("Using collection: " + controller.getCurrentCollectionName());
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
        System.out.println("\nCollection: " + controller.getCurrentCollectionName());
        System.out.println("\nSelect operation:");
        System.out.println("  1. Show notes");
        System.out.println("  2. Add a note");
        System.out.println("  3. Delete a note");
        System.out.println("  4. Exit");

        while (true) {
            System.out.print("You have selected: ");
            String input = scanner.nextLine().trim();

            if (EXIT_COMMANDS.contains(input.toLowerCase())) {
                return null;
            }
            if (input.equals("-h") || input.equals("--help")) {
                printHelp();
                continue;
            }
            if (input.matches("[1-3]"))
                return input;

            System.out.println("Invalid option.");
        }
    }

    private void printHelp() {
        System.out.println("Notes Tool Help");
        System.out.println();
        System.out.println("This tool allows users to manage short single-line notes.");
        System.out.println("Collections are selected interactively at startup.");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  java notes.Main");
        System.out.println("  java notes.Main -h | --help");
        System.out.println("  Type 'exit' anytime to quit the program.");
        System.out.println();
    }

    private void printResult(String result) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(result);
        System.out.println(SEPARATOR);
    }

}