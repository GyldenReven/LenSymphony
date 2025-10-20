package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

@Testable
class SimpleNoteTest {

    @Test
    void testGetFrequency_A4() {
        // Arrange : A4 = 440 Hz
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.QUARTER; 
        SimpleNote note = new SimpleNote(pitch, value);

        // Act
        double actualFrequency = note.getFrequency();

        // Assert
        assertEquals(440.0, actualFrequency, 0.01, "La fréquence d'A4 devrait être 440 Hz.");
    }

    @Test
    void testGetDuration_EighthNote_At60BPM() {
        // Arrange : 1/8 note at 60 BPM = (4 * 60000 / 60) * 0.125 = 500 ms
        NotePitch pitch = NotePitch.of(PitchClass.G, 3);
        NoteValue value = NoteValue.EIGHTH;
        SimpleNote note = new SimpleNote(pitch, value);
        int tempo = 60;

        // Act
        int duration = note.getDuration(tempo);

        // Assert
        assertEquals(500, duration, "Une croche à 60 BPM devrait durer 500 ms.");
    }

    @Test
    void testSharpFlatAlterations() {
        // Arrange : A4 = 440 Hz → A#4 = 466.16 Hz → B4 = 493.88 Hz
        NotePitch a4 = NotePitch.of(PitchClass.A, 4);
        NotePitch aSharp4 = a4.sharp();
        NotePitch b4 = aSharp4.sharp(); // ou NotePitch.of(PitchClass.B, 4)

        // Assert
        assertEquals(440.0, a4.frequency(), 0.1);
        assertEquals(466.16, aSharp4.frequency(), 0.1);
        assertEquals(493.88, b4.frequency(), 0.1);
    }
}
