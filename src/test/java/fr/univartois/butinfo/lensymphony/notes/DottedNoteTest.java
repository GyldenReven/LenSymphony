
package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

/**
 * the DottedNoteTest class to test the class DottedNote
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
@Testable
class DottedNoteTest {

    /**
     * Test the getDuration method
     */
    @Test
    void testGetDuration_ReturnsDurationTimes1Point5() {
        int tempo = 120;
        NotePitch pitch = NotePitch.of(PitchClass.C, 4);
        NoteValue value = NoteValue.HALF;
        double expectedBaseDuration = (60000.0 * 4 / tempo) * 0.5;
        int expectedDottedDuration = (int) Math.round(expectedBaseDuration * 1.5);
        Note simpleNote = new SimpleNote(pitch, value);
        Note dottedNote = new DottedNote(simpleNote);
        int actualDuration = dottedNote.getDuration(tempo);
        assertEquals(expectedDottedDuration, actualDuration);
    }

    /**
     * Test the getDuration method with a very slow tempo
     */
    @Test
    void testGetDurationWithVerySlowTempo() {
        int tempo = 20;
        NotePitch pitch = NotePitch.of(PitchClass.E, 3);
        NoteValue value = NoteValue.EIGHTH;
        Note simpleNote = new SimpleNote(pitch, value);
        Note dottedNote = new DottedNote(simpleNote);
        int baseDuration = simpleNote.getDuration(tempo);
        int dottedDuration = dottedNote.getDuration(tempo);
        assertEquals((int) Math.round(baseDuration * 1.5), dottedDuration);
    }

    /**
     * Test the getDuration method with a fast tempo
     */
    @Test
    void testGetDurationWithFastTempo() {
        int tempo = 300;
        NotePitch pitch = NotePitch.of(PitchClass.G, 5);
        NoteValue value = NoteValue.SIXTEENTH;
        Note simpleNote = new SimpleNote(pitch, value);
        Note dottedNote = new DottedNote(simpleNote);
        int baseDuration = simpleNote.getDuration(tempo);
        int dottedDuration = dottedNote.getDuration(tempo);
        assertEquals((int) Math.round(baseDuration * 1.5), dottedDuration);
    }

}
