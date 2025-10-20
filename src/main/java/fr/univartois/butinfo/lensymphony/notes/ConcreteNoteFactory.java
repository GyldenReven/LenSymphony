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
     * Creates a rest with the given value.
     *
     * @param value The value of the rest.
     *
     * @return The created rest.
     */
    @Override
    public Note createRest(NoteValue value) {
        Rest rest = new Rest(value);
        return rest;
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
        SimpleNote note = new SimpleNote(pitch, value);
        return note;
    }
    
    /**
     * Creates a dotted note from the given existing note.
     *
     * TODO: Make our own implementation.
     */
    @Override
    public Note createDottedNote(Note note) {
        return null;
    }
    
    /**
     * Creates a note representing a fermata on the given note.
     *
     * TODO: Make our own implementation.
     */
    @Override
    public Note createFermataOn(Note note) {
        return null;
    }
    
    /**
     * Creates a note representing the tie of the given notes.
     *
     * TODO: Make our own implementation.
     */
    @Override
    public Note createTiedNotes(List<Note> notes) {
        return null;
    }
}

