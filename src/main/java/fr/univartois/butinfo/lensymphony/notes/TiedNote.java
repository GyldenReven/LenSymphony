/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.List;

/**
 * TiedNote is a class that represents notes of the same pitch tied
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class TiedNote implements Note {
    /**
     * notes is the list of notes tied together
     */
    private List<Note> notes;
    
    /**
     * Create a new empty instance of TiedNote.
     */
    public TiedNote() {
        notes = new ArrayList<>();
    }
    
    /**
     * Add a note to the list of tied notes
     * 
     * @param note the note to add
     */
    public void add(Note note) {
        notes.add(note);
    }
    
    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.notes.Note#getFrequency()
     */
    @Override
    public double getFrequency() {
        if (!notes.isEmpty()) {
            return notes.get(0).getFrequency();
        }
        return 0;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.notes.Note#getDuration(int)
     */
    @Override
    public int getDuration(int tempo) {
        int duration = 0;
        for (Note note : notes) {
            duration += note.getDuration(tempo);
        }
        return duration;
    }
    
}

