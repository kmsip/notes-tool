package notes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Collection {
    private String name;
    private String filePath;
    private List<String> notes;

    // laadib olemasoleva collectioni või loob uue
    public Collection(String name) {
        this.name = name;
        this.filePath = "COLLECTIONS/" + name + ".txt";
        this.notes = new ArrayList<>();
        loadCollection();
    }

    // Loob faili, kui see ei eksisteeri
    private void createFileIfNotExist() {
        try {
            File file = new File(filePath);
            if (file.createNewFile()) {
                System.out.println("Collection file created: " + file.getName());
            }
        } catch (IOException e) {
            System.out.println("Error creating collection file.");
            e.printStackTrace();
        }
    }

    // Laeb olemasoleva faili sisu notes listi
    private void loadCollection() {
        createFileIfNotExist();
        try {
            File file = new File(filePath);
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                notes.add(reader.nextLine());
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading collection.");
            e.printStackTrace();
        }
    }

    // Salvesta kõik märkmed faili
    public void saveCollection() {
        try (java.io.FileWriter writer = new java.io.FileWriter(filePath)) {
            for (String note : notes) {
                writer.write(note + System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error saving collection.");
            e.printStackTrace();
        }
    }

    // Tagasta notes list
    public List<String> getNotes() {
        return notes;
    }

    // Tagasta collectioni nimi (vajadusel Notes.java jaoks)
    public String getName() {
        return name;
    }
}