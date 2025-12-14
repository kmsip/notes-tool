package notes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Controller {

    private Collection currentCollection;

    private static final Set<String> RESERVED_NAMES = Set.of("-h", "--help", "exit");

    public Controller() {
        ensureCollectionsFolder();
    }

    private void ensureCollectionsFolder() {
        File dir = new File("COLLECTIONS");
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    public List<String> listCollections() {
        List<String> names = new ArrayList<>();
        File dir = new File("COLLECTIONS");

        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));
        if (files == null)
            return names;

        for (File file : files) {
            names.add(file.getName().replace(".txt", ""));
        }

        return names;
    }

    public boolean loadCollectionByIndex(int index) {
        List<String> collections = listCollections();
        if (index < 1 || index > collections.size()) {
            return false;
        }
        currentCollection = new Collection(collections.get(index - 1));
        return true;
    }

    public boolean loadCollectionByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        if (RESERVED_NAMES.contains(name)) {
            return false;
        }
        currentCollection = new Collection(name);
        return true;
    }

    public String getCurrentCollectionName() {
        return currentCollection == null ? "(none)" : currentCollection.getName();
    }

    // NOTES OSA

    public String showNotes() {
        if (currentCollection == null) {
            return "No collection loaded.";
        }

        List<String> notesList = currentCollection.getNotes();
        if (notesList.isEmpty()) {
            return "No notes found.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < notesList.size(); i++) {
            sb.append(String.format("%03d - %s%n", i + 1, notesList.get(i)));
        }

        return sb.toString();

    }

    public String addNote(String noteText) {
        if (currentCollection == null) {
            return "No collection loaded.";
        }
        if (noteText == null || noteText.trim().isEmpty()) {
            return "Cannot add empty note.";
        }

        currentCollection.getNotes().add(noteText);
        currentCollection.saveCollection();
        return "\"" + noteText + "\" added to " + currentCollection.getName();
    }

    public String deleteNote(int noteNumber) {

        if (currentCollection == null) {
            return "No collection loaded.";
        }

        List<String> notesList = currentCollection.getNotes();

        if (noteNumber < 1 || noteNumber > notesList.size()) {
            return "Invalid note number.";
        }

        String removed = notesList.remove(noteNumber - 1);
        currentCollection.saveCollection();
        return "\"" + removed + "\" deleted from " + currentCollection.getName();

    }

    public boolean validateNoteNumber(int noteNumber) {
        if (currentCollection == null) {
            return false;
        }
        return noteNumber >= 1 && noteNumber <= currentCollection.getNotes().size();
    }

}
