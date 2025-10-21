/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.staff;

import java.util.*;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type Staff
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public class Staff implements Iterable<Note> {

    /**
     * listNotes - A list of the notes of the staff
     */
    private List<Note> listNotes;
    
    /**
     * instrument - The instrument that will play the staff
     */
    private Instruments instrument;
    
    
    /**
     * Create a new instance of Staff
     * @param listNotes - The list of the notes
     * @param instrument - The instrument that will play the notes
     */
    public Staff(List<Note> listNotes, Instruments instrument) {
        this.listNotes = listNotes;
        this.instrument = instrument;
    }
    
    /**
     * Create a new instance of Staff
     * @param instrument - The instrument that will play the notes
     */
    public Staff(Instruments instrument) {
        listNotes = new LinkedList<>();
        this.instrument = instrument;
    }
    
    /*
     * (non-Javadoc)
     *
     * @see java.lang.Iterable#iterator()
     */
    @Override
    public Iterator<Note> iterator() {
        return listNotes.iterator();
    }
    
    /**
     * Add a note to the staff
     * @param note - Some note
     * @throws NullPointerException - If the note is null
     */
    public void addNote(Note note) throws NullPointerException{
        if (note == null) {
            throw new NullPointerException("The note doesn't exist !");
        }
        listNotes.add(note);
    }
    
    /**
     * Get the instrument of the staff
     * @return instrument - The instrument we want to get
     */
    public Instruments getInstrument() {
        return instrument;
    }

}

//
