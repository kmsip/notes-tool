package notes;

import java.util.List;

public class Notes {
    private Collection collection;

    public Notes(Collection collection) {
        this.collection = collection;
    }

    // Näita kõik märkmed
    public void showNotes() {
        List<String> notes = collection.getNotes();
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }
        for (int i = 0; i < notes.size(); i++) {
            System.out.printf("%03d - %s%n", i + 1, notes.get(i));
        }
    }

    // Lisa uus märge
    public void addNote(String note) {
        if (note == null || note.trim().isEmpty()) {
            System.out.println("Cannot add empty note.");
            return;
        }
        collection.getNotes().add(note);
        collection.saveCollection();
        System.out.println("\"" + note + "\" added to " + collection.getName());
    }

    // Kustuta märge numbri järgi
    public void deleteNote(int index) {
        List<String> notes = collection.getNotes();
        if (index < 1 || index > notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }
        String removed = notes.remove(index - 1);
        collection.saveCollection();
        System.out.println("\"" + removed + "\" deleted from " + collection.getName());
    }
}
