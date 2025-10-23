/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;


import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
/**
 * TestXylophoneNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestXylophoneNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
class TestXylophoneNoteSynthesizer {

    /**
     * synthesizer - A xylophone
     */
    private XylophoneNoteSynthesizer synthesizer;
    
    /**
     * The note factory used to create notes.
     */
    private static AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Before each test synth will get its instance
     */
    @BeforeEach
    void setUp() {
        synthesizer = XylophoneNoteSynthesizer.getInstance();
    }

    /**
     * Try if it creates a array with correct values
     */
    @Test
    void testSynthesizeWithValidNote() {
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER);
        int tempo = 120; 
        double volume = 0.5;

        double[] samples = synthesizer.synthesize(note, tempo, volume);

        assertNotNull(samples, "The samples array should not be null");
        assertTrue(samples.length > 0, "The samples array should not be empty");

        // vérifier que les valeurs sont dans une plage raisonnable
        for (double sample : samples) {
            assertFalse(Double.isNaN(sample), "Samples should not be NaN");
            assertFalse(Double.isInfinite(sample), "Samples should not be infinite");
            assertTrue(sample >= -1.0 && sample <= 1.0, "Samples should be in the range [-1, 1]");
        }
    }

    /**
     * Try if no sound is created when meeting a rest
     */
    @Test
    void testSynthesizeWithSilenceNote() {
        Note silence = noteFactory.createRest(NoteValue.QUARTER);
        int tempo = 120;
        double volume = 0.5;

        double[] samples = synthesizer.synthesize(silence, tempo, volume);

        assertNotNull(samples, "Samples array should not be null even for silence");
        assertTrue(samples.length > 0, "Samples should have length > 0 for rest");
        
        for (double sample : samples) {
            assertEquals(0.0, sample, 1e-9, "Samples should be zero for silence");
        }
    }


    /**
     * Try if the length of the samples array is of the expected length
     */
    @Test
    void testSampleLengthCorrespondsToDuration() {
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.G, 4), NoteValue.HALF);
        int tempo = 60; 
        double volume = 0.7;

        double[] samples = synthesizer.synthesize(note, tempo, volume);

        int expectedLength = 2 * NoteSynthesizer.SAMPLE_RATE;

        assertEquals(expectedLength, samples.length, "Sample length should match note duration");
    }
}


