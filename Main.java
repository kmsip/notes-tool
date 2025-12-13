package notes;

import notes.Collection;
import notes.ConsoleUI;
import notes.Controller;
import notes.Notes;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Show usage on: no args, too many args, or help flag
        if (args.length != 1 || args[0].equals("-h") || args[0].equals("--help")) {
            printUsage();
            return;
        }

        String collectionName = args[0];

        // Normal program flow
        Collection collection = new Collection(collectionName);
        notes.Notes notes = new notes.Notes(collection);
        Controller controller = new Controller(notes);

        ConsoleUI ui = new ConsoleUI(new Scanner(System.in), controller);
        ui.run();
    }

    private static void printUsage() {
        System.out.println("Usage: java Notes.java [COLLECTION]\n");
        System.out.println("This tool allows users to manage short single-line notes within a collection.\n");
        System.out.println("Options:");
        System.out.println("-h, --help       Show this help message and exit");
        System.out.println("[COLLECTION]     The name of the collection to manage");
    }
}
