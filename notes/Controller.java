package notes;

import java.util.List;

import notes.Collection;
import notes.Notes;


public class Controller {

    private Collection currentCollection;
    private Notes notes;



    public boolean loadCollection(String collectionName)
    {

        if (collectionName == null || collectionName.trim().isEmpty())
        {
            return false;
        }

        try{

            currentCollection = new Collection(collectionName);
            notes = new Notes(currentCollection);
            return true;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }

    }


    public boolean saveCollection()
    {
        if (currentCollection == null)
        {
            return false;
        }

        try 
        {
            currentCollection.saveCollection();
            return true;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
        
    }

    public boolean switchCollection (String collectionName)
    {
        if(!saveCollection()){

            return loadCollection(collectionName);
        }
    }

    public String getCurentCollectionName()
    {
        if (currentCollection == null) {
            return false;
        }
    }





    public String showNotes()
    {
        if (currentCollection == null)
        {
            return "No collection loaded.";
        }

        List<String> notesList = currentCollection.getNotes();
        if(notesList.isEmpty()){
            return "No notes found.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < notesList.size(); i++){
            sb.append(String.format("%03d - %s%n", i + 1, notesList.get(i)));
        }

        return sb.toString();

    }

    public String addNote(String noteText)
    {
       if ( currentCollection == null){
        return "No collection loaded.";
       }
       if(noteText == null || noteText.trim().isEmpty()) 
        {
            return "Cannot add empty note."
        }

        currentCollection.getNotes().add(noteText);
        saveCollection();
        return "\"" + noteText + "\" added to" + currentCollection.getName();
    }


    public String deleteNote(int noteNumber){

        if (currentCollection == null)
        {
            return "No collection loaded.";
        }

        List<String> notesList = currentCollection.getNotes();

        if (noteNumber < 1 || noteNumber > notesList.size()){
            return "Invalid note number.";
        }

        String removed = notesList.remove(noteNumber - 1);
        saveCollection()
        return "\"" + removed + "\" deleted from" + currentCollection.getName();

    }

    public boolean validateNoteNumber(int noteNumber)
    {
        if (currentCollection == null)
        {
            return noteNumber >= 1 && noteNumber <= currentCollection.getNotes().size();
        }
    }
    


}
