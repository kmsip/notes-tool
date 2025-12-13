package notes;

import notes.Collection;
import notes.ConsoleUI;
import notes.Controller;
import notes.Notes;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleUI ui = new ConsoleUI(scanner, //ciphers); 
            ui.run();
        }

    }

}
