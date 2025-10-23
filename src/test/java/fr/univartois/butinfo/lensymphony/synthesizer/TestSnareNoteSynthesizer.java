/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SnareNoteSynthesizerTest type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
class TestSnareNoteSynthesizer {

    /**
     * synth - A snare
     */
    private SnareNoteSynthesizer synth;
    
    /**
     * The note factory used to create notes.
     */
    private static AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Before each test synth will get its instance
     */
    @BeforeEach
    void setUp() {
        synth = SnareNoteSynthesizer.getInstance();
    }

    /**
     * Try if both instances are the same
     */
    @Test
    void testSingletonInstance() {
        SnareNoteSynthesizer s1 = SnareNoteSynthesizer.getInstance();
        SnareNoteSynthesizer s2 = SnareNoteSynthesizer.getInstance();
        assertSame(s1, s2, "SnareNoteSynthesizer should follow the singleton pattern");
    }

    /**
     * Try to return an array of 0's if the note is a silence
     */
    @Test
    void testSilenceNoteProducesZeroSamples() {
        Note silence = noteFactory.createRest(NoteValue.EIGHTH); 
        int tempo = 120;
        double volume = 0.8;

        double[] result = synth.synthesize(silence, tempo, volume);

        int expectedLength = NoteSynthesizer.SAMPLE_RATE * silence.getDuration(tempo) / 1000;
        assertEquals(expectedLength, result.length,
                "A silent note should generate an array of samples of the correct length");

        for (double sample : result) {
            assertEquals(0.0, sample, 1e-12,
                    "All samples of a silent note should be zero");
        }
    }

    /**
     * Try if the number if samples equals the expected number
     */
    @Test
    void testGeneratesExpectedNumberOfSamples() {
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
        int tempo = 120;
        double volume = 1.0;

        double[] samples = synth.synthesize(note, tempo, volume);

        int expected = NoteSynthesizer.SAMPLE_RATE * note.getDuration(tempo) / 1000;
        assertEquals(expected, samples.length, 5,
                "The number of samples should match duration * SAMPLE_RATE");
    }

    /**
     * Try if the values of samples are the expected sound value
     */
    @Test
    void testAmplitudeWithinBounds() {
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.EIGHTH);
        int tempo = 120;
        double volume = 0.6;

        double[] samples = synth.synthesize(note, tempo, volume);

        double max = volume;

        for (double s : samples) {
            double epsilon = 1e-12;
            assertTrue(s >= -max - epsilon && s <= max + epsilon,
                    "Samples should remain within the range [-V*e, +V*e]");
        }
    }
}

