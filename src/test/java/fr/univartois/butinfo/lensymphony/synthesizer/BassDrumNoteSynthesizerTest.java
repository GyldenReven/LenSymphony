/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.lensymphony.notes.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BassDrumNoteSynthesizerTest type
 *
 * @author timothee.gros
 * @version 0.1.1
 */
class BassDrumNoteSynthesizerTest {

    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static final AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Test that getInstance() always returns the same object (singleton pattern)
     */
    @Test
    void testSingletonInstance() {
        BassDrumNoteSynthesizer instance1 = BassDrumNoteSynthesizer.getInstance();
        BassDrumNoteSynthesizer instance2 = BassDrumNoteSynthesizer.getInstance();
        assertSame(instance1, instance2, "getInstance() should always return the same singleton instance.");
    }

    /**
     * Test that the synthesized sound is not null and has a valid length
     */
    @Test
    void testSynthesizeProducesValidOutput() {
        BassDrumNoteSynthesizer synth = BassDrumNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 2), NoteValue.QUARTER);

        double[] sound = synth.synthesize(note, 100, 0.8);

        assertNotNull(sound, "The synthesized sound array should not be null.");
        assertTrue(sound.length > 0, "The synthesized sound array should contain at least one sample.");

        for (double sample : sound) {
            assertFalse(Double.isNaN(sample), "Samples should not be NaN.");
            assertFalse(Double.isInfinite(sample), "Samples should not be infinite.");
        }
    }

    /**
     * Test that the amplitude of the sound remains within the expected volume range
     */
    @Test
    void testAmplitudeWithinVolumeRange() {
        BassDrumNoteSynthesizer synth = BassDrumNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 2), NoteValue.QUARTER);

        double volume = 0.5;
        double[] sound = synth.synthesize(note, 120, volume);

        for (double sample : sound) {
            assertTrue(sample <= volume + 0.01 && sample >= -volume - 0.01,
                    "Samples must remain within [-volume, +volume].");
        }
    }

    /**
     * Test that the sound amplitude decreases over time
     */
    @Test
    void testAmplitudeDecayOverTime() {
        BassDrumNoteSynthesizer synth = BassDrumNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 2), NoteValue.HALF);

        double[] sound = synth.synthesize(note, 100, 1.0);
        int midpoint = sound.length / 2;

        double avgStart = 0.0;
        double avgEnd = 0.0;

        for (int i = 0; i < midpoint; i++) {
            avgStart += Math.abs(sound[i]);
        }
        for (int i = midpoint; i < sound.length; i++) {
            avgEnd += Math.abs(sound[i]);
        }

        avgStart /= midpoint;
        avgEnd /= (sound.length - midpoint);

        assertTrue(avgEnd < avgStart,
                "The average amplitude at the end should be lower than at the beginning (decay effect).");
    }
}
