/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

/**
 * Le type TiedNoteTest
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
@Testable
class TiedNoteTest {

    /**
     *  Tests to get the frequency of tied notes A4
     */
    @Test
    void testGetFrequency_A4() {
        TiedNote notes = new TiedNote();
        
        // Arrange : A4 = 440 Hz
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.QUARTER; 

        notes.add(new SimpleNote(pitch, value));
        notes.add(new SimpleNote(pitch, value));

        // Act
        double actualFrequency = notes.getFrequency();

        // Assert
        assertEquals(440.0, actualFrequency, 0.01, "La fréquence d'A4 devrait être 440 Hz.");
    }

    /**
     *  Tests to get the duration of an eighth and a quarter at 60 BPM
     */
    @Test
    void testGetDuration_EighthNote_At60BPM() {
        TiedNote notes = new TiedNote();

        // Arrange : 1/8 note at 60 BPM = (4 * 60000 / 60) * 0.125 = 500 ms
        NotePitch pitch = NotePitch.of(PitchClass.G, 3);
        NoteValue value = NoteValue.EIGHTH;
        notes.add(new SimpleNote(pitch, value));
        value = NoteValue.QUARTER;
        notes.add(new SimpleNote(pitch, value));
        int tempo = 60;

        // Act
        int duration = notes.getDuration(tempo);

        // Assert
        assertEquals(1500, duration, "The total duration of the notes should be 1500");
    }
}
