/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.*;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * TestSoundNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */

@Testable
class TestSoundNoteSynthesizer {
    
    /**
     * ConstantSynthesizer type
     * A type created only for the test
     *
     * @author evan.lenglart
     *
     * @version 0.1.0
     */
    static class ConstantSynthesizer implements NoteSynthesizer {
        /**
         * constantValue - Some value
         */
        private final double constantValue;

        /**
         * Create a new instance of ConstantSynthesizer.
         * @param constantValue - Some value
         */
        public ConstantSynthesizer(double constantValue) {
            this.constantValue = constantValue;
        }

        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            double[] samples = new double[100];
            Arrays.fill(samples, constantValue);
            return samples;
        }

    }

    /**
     * baseSynth - The syntheiszer for the test
     */
    private NoteSynthesizer baseSynth;
    
    /**
     * dummyNote - Some note
     */
    private Note dummyNote;

    /**
     * Before each test
     */
    @BeforeEach
    void setup() {
        baseSynth = new ConstantSynthesizer(0.5);
        dummyNote = null;
    }

    /**
     * Try if the noise is added to the original sound
     */
    @Test
    void testNoiseIsAdded() {
        int noiseIntensity = 2;
        NoteSynthesizer noisySynth = new SoundNoteSynthesizer(baseSynth, noiseIntensity);

        double[] originalSamples = baseSynth.synthesize(dummyNote, 120, 1.0);
        double[] noisySamples = noisySynth.synthesize(dummyNote, 120, 1.0);

        assertEquals(originalSamples.length, noisySamples.length);

        boolean modified = false;
        for (int i = 0; i < originalSamples.length; i++) {
            if (originalSamples[i] != noisySamples[i]) {
                modified = true;
                break;
            }
        }
        assertTrue(modified, "At least one sample should be modified by the noise");
    }

    /**
     * Try if the noise added is in range
     */
    @Test
    void testNoiseIntensityBounds() {
        int noiseIntensity = 2;
        NoteSynthesizer noisySynth = new SoundNoteSynthesizer(baseSynth, noiseIntensity);

        double[] originalSamples = baseSynth.synthesize(dummyNote, 120, 1.0);
        double[] noisySamples = noisySynth.synthesize(dummyNote, 120, 1.0);

        for (int i = 0; i < originalSamples.length; i++) {
            double diff = noisySamples[i] - originalSamples[i];
            assertTrue(diff >= -noiseIntensity && diff <= noiseIntensity, "Noise added should be within the specified bounds");
        }
    }

    /**
     * Try if the sound doesn't change if the intensity is zero
     */
    @Test
    void testZeroNoiseIntensity() {
        int noiseIntensity = 0;
        NoteSynthesizer noisySynth = new SoundNoteSynthesizer(baseSynth, noiseIntensity);

        double[] originalSamples = baseSynth.synthesize(dummyNote, 120, 1.0);
        double[] noisySamples = noisySynth.synthesize(dummyNote, 120, 1.0);

        assertArrayEquals(originalSamples, noisySamples, "No noise should be added when intensity is zero");
    }
}

