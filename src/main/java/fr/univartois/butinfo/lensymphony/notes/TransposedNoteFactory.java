/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;


/**
 * Le type AlteredNoteFactory
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */

public class TransposedNoteFactory implements AbstractNoteFactory {

    
    /**
     * transposition - the number of semitones we want to transpose
     */
    private int transposition;
    
    /**
     * Create a new instance of TransposedNoteFactory.
     * @param transposition - the number of semitones to transpose a note
     */
    public TransposedNoteFactory(int transposition) {
        this.transposition = transposition;
    }
    
    /**
     * 
     * Transpose the original note with the number of semitiones
     * 
     * @param originalPitch - The original pitch of the note
     * @return - The transposed note
     */
    private NotePitch transpose(NotePitch originalPitch) {
        return originalPitch.alter(transposition);
    }

    @Override
    public Note createRest(NoteValue value) {
        return new Rest(value);
    }

    @Override
    public Note createNote(NotePitch pitch, NoteValue value) {
        NotePitch transposedPitch = transpose(pitch);
        return new SimpleNote(transposedPitch, value);
    }

    @Override
    public Note createDottedNote(Note note) {
        return new DottedNote(note);
    }

    @Override
    public Note createFermataOn(Note note) {
        return new FermataNote(note);
    }

    @Override
    public Note createTiedNotes(List<Note> notes) {
        TiedNote tiedNote = new TiedNote();
        for (Note note : notes) {
            tiedNote.add(note);
        }
        return tiedNote;
    }
}


