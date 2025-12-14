package notes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (args.length == 1 &&
                (args[0].equals("-h") || args[0].equals("--help"))) {
            printUsage();
            return;
        }

        Controller controller = new Controller();

        ConsoleUI ui = new ConsoleUI(new Scanner(System.in), controller);
        ui.run();
    }

    private static void printUsage() {
        System.out.println("Notes Tool");
        System.out.println();
        System.out.println("This tool allows users to manage short single-line notes.");
        System.out.println("Collections are selected interactively at startup.");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  java notes.Main");
        System.out.println("  java notes.Main -h | --help");
    }
}
