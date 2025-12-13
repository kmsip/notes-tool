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
    // private final List<Cipher> ciphers;

    public ConsoleUI(Scanner scanner, ) {
        this.scanner = scanner;
       // this.ciphers = ciphers;
    }

    public void run() {
        printWelcome();

        while (true) {
            String operation = selectOperation();
            if (operation == null)
                break;

            String result = operation.equals("1")
            

            printResult(result, operation.equals("1"));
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

            if (input.equals("-h") || input.equals("--help") || input.equals("")) {
                printHelp();
            }

            if (input.equals(EXIT_COMMAND)) {
                return null;
            }

            if (input.equals("3")) {
                // return input;
                continue;
            }

            // if (input.equals("1") || input.equals("2")) {
            // return input;
            // }

            System.out.println("Incorrect operation! Please select 1, 2, 3, or select 4 to exit.");
        }
    }

    private void printHelp() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  HELP");
        System.out.println(SEPARATOR);
        System.out.println("Usage: java Notes.java [COLLECTION]\n\n");
        System.out.println("This tool allows users to manage short single-line notes within a collection.\n\n");
        System.out.println("Options:\n");
        System.out.println("-h, --help       Show this help message and exit\n");
        System.out.println("[COLLECTION]     The name of the collection to manage");
        System.out.println(SEPARATOR);
    }
}