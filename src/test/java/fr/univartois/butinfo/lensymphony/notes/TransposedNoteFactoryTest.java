package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * TransposedNoteFactoryTest type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
class TransposedNoteFactoryTest {

    /**
     * factory - The factory for transposed notes
     */
    private TransposedNoteFactory factory;

    /**
     * Before every test, set up a transposation of 2 semitones
     */
    @BeforeEach
    void setUp() {
        factory = new TransposedNoteFactory(2);
    }

    /**
     * Try if a note is transposed correctly
     */
    @Test
    void testCreateNoteTransposedCorrectly() {
        NotePitch original = NotePitch.of(PitchClass.C, 4); // Do4
        Note note = factory.createNote(original, NoteValue.QUARTER);
        
        assertNotNull(note);
        assertEquals(NotePitch.of(PitchClass.D, 4).frequency(), note.getFrequency(), 0.001);
        assertEquals(NoteValue.QUARTER.duration(120), note.getDuration(120));
    }

    /**
     * Try if a rest if successfully created, even with a transposition
     */
    @Test
    void testCreateRest() {
        Note rest = factory.createRest(NoteValue.HALF);
        assertNotNull(rest);
        assertEquals(NoteValue.HALF.duration(100), rest.getDuration(100));
    }

    /**
     * Try if a dotted note if successfully created, even with a transposed note
     */
    @Test
    void testCreateDottedNote() {
        Note baseNote = factory.createNote(NotePitch.of(PitchClass.E, 4), NoteValue.QUARTER);
        Note dotted = factory.createDottedNote(baseNote);

        assertEquals(baseNote.getFrequency(), dotted.getFrequency(), 0.001);
        assertEquals((int) (baseNote.getDuration(120) * 1.5), dotted.getDuration(120));
    }

    /**
     * Try if a fermata if successfully created, even with a transposed note
     */
    @Test
    void testCreateFermataOn() {
        Note baseNote = factory.createNote(NotePitch.of(PitchClass.F, 4), NoteValue.EIGHTH);
        Note fermata = factory.createFermataOn(baseNote);

        assertEquals(baseNote.getFrequency(), fermata.getFrequency(), 0.001);
        assertEquals(baseNote.getDuration(120) * 2, fermata.getDuration(120));
    }

    /**
     * Try if tied notes are successfully created, even with transposed notes
     */
    @Test
    void testCreateTiedNotes() {
        Note note1 = factory.createNote(NotePitch.of(PitchClass.G, 4), NoteValue.QUARTER);
        Note note2 = factory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.HALF);
        
        Note tied = factory.createTiedNotes(List.of(note1, note2));

        assertNotNull(tied);
        assertEquals(note1.getFrequency(), tied.getFrequency(), 0.001);
        assertEquals(note1.getDuration(120) + note2.getDuration(120), tied.getDuration(120));
    }
}
