/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    

}

