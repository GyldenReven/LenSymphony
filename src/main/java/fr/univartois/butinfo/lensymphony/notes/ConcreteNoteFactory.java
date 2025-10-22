/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;

/**
 * Le type ConcreteNoteFactory
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
public class ConcreteNoteFactory implements AbstractNoteFactory {
    
    /**
     * Declaration of the unique instance of ConcreteNoteFactory
     */
    private static final ConcreteNoteFactory INSTANCE = new ConcreteNoteFactory();
    
    /**
     * Disables instantiation
     */
    private ConcreteNoteFactory() {
        
    }
    
    /**
     * Returns the unique instance of ConcreteNoteFactory
     *
     * @return The unique instance of ConcreteNoteFactory.
     */
    public static ConcreteNoteFactory getInstance() {
        return INSTANCE;
    }
    
    /**
     * Creates a rest with the given value.
     *
     * @param value The value of the rest.
     *
     * @return The created rest.
     */
    @Override
    public Note createRest(NoteValue value) {
        return new Rest(value);
    }
    
    /**
     * Creates a note with the given pitch and value.
     *
     * @param pitch The pitch of the note.
     * @param value The value of the note.
     *
     * @return The created note.
     */
    @Override
    public Note createNote(NotePitch pitch, NoteValue value) {
        return new SimpleNote(pitch, value);
    }
    
    /**
     * Creates a dotted note from the given existing note.
     *
     * @param note The existing note on which to add a dot.
     *
     * @return The created dotted note.
     */
    @Override
    public Note createDottedNote(Note note) {
        return new DottedNote(note);
    }
    
    /**
     * Creates a note representing a fermata on the given note.
     *
     * @param note The note on which to add a fermata.
     *
     * @return The created note with a fermata.
     */
    @Override
    public Note createFermataOn(Note note) {
        return new FermataNote(note);
    }
    
    /**
     * Creates a note representing the tie of the given notes.
     *
     * @param notes The notes to tie together.
     *
     * @return The created tied note.
     */
    @Override
    public Note createTiedNotes(List<Note> notes) {
        TiedNote tiedNote = new TiedNote();
        
        for(Note note : notes) {
            tiedNote.add(note);
        }
        
        return tiedNote;
    }
}

