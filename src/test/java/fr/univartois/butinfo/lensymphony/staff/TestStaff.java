/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.staff;


/**
 * Le type TestStaff
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * TestStaff type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
class TestStaff {

    /**
     * A Staff attrubute
     */
    private Staff staff;
    
    /**
     * A note
     */
    private Note note1;
    
    /**
     * Another note
     */
    private Note note2;
    
    /**
     * A factory to creathe the notes
     */
    private AbstractNoteFactory factory;

    /**
     * Setting the TestStaff Class
     */
    @BeforeEach
    void setUp() {
        staff = new Staff(Instruments.KAZOO); 
        factory = ConcreteNoteFactory.getInstance();
        note1 = factory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER);
        note2 = factory.createNote(NotePitch.of(PitchClass.E, 5), NoteValue.QUARTER);
    }
    

    /**
     * Try to add a note to the staff and that the iterator run through a note in the correct order
     */
    @Test
    void testAddNoteAndIterator() {
        staff.addNote(note1);
        staff.addNote(note2);

        Iterator<Note> iterator = staff.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(note1, iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(note2, iterator.next());

        assertFalse(iterator.hasNext());
    }

    /**
     * Try to get the instrument of the staff
     */
    @Test
    void testGetInstrument() {
        assertEquals(Instruments.KAZOO, staff.getInstrument());
    }

    /**
     * Try to iterate when the staff is empty
     */
    @Test
    void testIteratorNoElements() {
        Iterator<Note> iterator = staff.iterator();
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    /**
     * try to add a null vote, creating an exception
     */
    @Test
    void testAddNullNote() {
        assertThrows(NullPointerException.class, () -> staff.addNote(null));
    }
}


