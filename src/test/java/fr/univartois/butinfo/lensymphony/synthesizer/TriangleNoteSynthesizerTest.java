/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.SimpleNote;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link TriangleNoteSynthesizer} class.
 * <p>
 * This class verifies the correct behavior of the singleton pattern
 * and tests the sound synthesis formula based on the given mathematical model:
 * 
 * <pre>
 * Math.exp(-5 * (0.5 + 0.3 * j)) * Math.sin(4 * Math.PI * (1800 + 800 * j) * time)
 * </pre>
 * </p>
 *
 * The tests ensure:
 * <ul>
 * <li>The singleton instance is unique</li>
 * <li>The generated waveform values are within the expected range [-1, 1]</li>
 * <li>The synthesizer produces a valid output for a given input</li>
 * </ul>
 */
@Testable
class TriangleNoteSynthesizerTest {

    private static TriangleNoteSynthesizer synthesizer;

    /**
     * Initializes the singleton instance before all tests.
     */
    @BeforeAll
    static void setUp() {
        synthesizer = TriangleNoteSynthesizer.getInstance();
    }

    /**
     * Ensures that the singleton pattern is correctly implemented.
     */
    @Test
    @DisplayName("Singleton pattern should return the same instance")
    void testSingletonInstance() {
        TriangleNoteSynthesizer instance1 = TriangleNoteSynthesizer.getInstance();
        TriangleNoteSynthesizer instance2 = TriangleNoteSynthesizer.getInstance();
        assertSame(instance1, instance2, "getInstance() should always return the same object");
    }

    /**
     * Checks that the synthesizer can generate a sequence of samples without throwing
     * errors.
     */
    @Test
    @DisplayName("Synthesizer should generate a valid waveform array")
    void testWaveformGeneration() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 1);
        Note note = new SimpleNote(pitch, NoteValue.QUARTER);
        int tempo = 120;
        double volume = 1.0;

        double[] samples = synthesizer.synthesize(note, tempo, volume);
        
        assertNotNull(samples, "Waveform array should not be null");

        for (double s : samples) {
            assertTrue(s >= -1.0 && s <= 1.0, "Each sample should be in the range [-1, 1]");
        }
    }

}
