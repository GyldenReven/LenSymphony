/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;


/**
 * Le type ConcreteNoteFactoryTest
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
@Testable
class ConcreteNoteFactoryTest {
    /**
     * Declaration of the factory
     */
    private AbstractNoteFactory factory;
    
    /**
     * Setting the factory
     */
    @BeforeEach
    void set() {
        factory = ConcreteNoteFactory.getInstance();
    }
    
    /**
     * Testing the creation of a rest using an instance of ConcreteNoteFactory
     */
    @Test
    void testCreateRest() {
        NoteValue value = NoteValue.EIGHTH;
        Note rest = factory.createRest(value);
        
        assertNotNull(rest, "A created rest can't be null");
        assertTrue(rest instanceof Rest, "A created rest must be an instance of the class Rest");
    }
    
    /**
     * Testing the creation of a simple note using an instance of ConcreteNoteFactory
     */
    @Test
    void testCreateNote() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.QUARTER; 
        Note note = factory.createNote(pitch, value);
        
        assertNotNull(note, "A created simple note can't be null");
        assertTrue(note instanceof SimpleNote, "A created simple note must be an instance of the class SimpleNote");
    }
    
    /**
     * Testing the creation of a dotted note using an instance of ConcreteNoteFactory
     */
    @Test
    void testCreateDottedNote() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.QUARTER; 
        Note note = factory.createNote(pitch, value);
        Note dottedNote = factory.createDottedNote(note);
        
        assertNotNull(dottedNote, "A created dotted note can't be null");
        assertTrue(dottedNote instanceof DottedNote, "A created dotted note must be an instance of the class DottedNote");
    }
    
    /**
     * Testing the creation of tied notes using an instance of ConcreteNoteFactory
     */
    @Test
    void testCreateTiedNotes() {
        List<Note> notes = List.of(
                factory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH),
                factory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH));
        Note tiedNotes = factory.createTiedNotes(notes);
        
        assertNotNull(tiedNotes, "Created tied notes note can't be null");
        assertTrue(tiedNotes instanceof TiedNote, "Created tied notes must be an instance of the class TiedNotes");  
    }
    
    /**
     * Testing the creation of a note with a fermata using an instance of ConcreteNoteFactory
     */
    @Test
    void testCreateFermataOn() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.QUARTER; 
        Note note = factory.createNote(pitch, value);
        Note fermataNote = factory.createFermataOn(note);
        
        assertNotNull(fermataNote, "A created note with a fermata can't be null");
        assertTrue(fermataNote instanceof FermataNote, "A created note with a fermata must be an instance of the class FermataNote"); 
    }
    

}

