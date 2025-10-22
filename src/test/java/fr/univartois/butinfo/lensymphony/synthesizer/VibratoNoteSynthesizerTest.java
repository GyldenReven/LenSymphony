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
 * TestVibratoNoteSynthesizer type
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
class VibratoNoteSynthesizerTest {
    
    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static final AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Test that a sound with vibrato is different from the base sound.
     */
    @Test
    void testVibratoChangesSound() {
        NoteSynthesizer baseSynth = PureSoundNote.getInstance();
        NoteSynthesizer vibratoSynth = new VibratoNoteSynthesizer(baseSynth, 5, 10);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double duration = 1.0;

        double[] baseSound = baseSynth.synthesize(note, 100, duration);
        double[] vibratoSound = vibratoSynth.synthesize(note, 100, duration);

        assertEquals(baseSound.length, vibratoSound.length, "Both sounds should have the same length.");

        boolean isDifferent = false;
        for (int i = 0; i < baseSound.length; i++) {
            if (Math.abs(baseSound[i] - vibratoSound[i]) > 1e-6) {
                isDifferent = true;
                break;
            }
        }

        assertTrue(isDifferent, "The vibrato should modify the sound compared to the base synthesizer.");
    }

    /**
     * Test that a depth of 0 produces the same sound as the base synthesizer.
     */
    @Test
    void testZeroDepthProducesSameSound() {
        NoteSynthesizer baseSynth = PureSoundNote.getInstance();
        NoteSynthesizer vibratoSynth = new VibratoNoteSynthesizer(baseSynth, 0, 10);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 5), NoteValue.HALF);
        double duration = 0.5;

        double[] baseSound = baseSynth.synthesize(note, 120, duration);
        double[] vibratoSound = vibratoSynth.synthesize(note, 120, duration);

        assertArrayEquals(baseSound, vibratoSound, 1e-6,
                "With depth 0, the vibrato should not alter the sound.");
    }

    /**
     * Test that the vibrato does not produce values outside the expected amplitude range.
     */
    @Test
    void testAmplitudeRange() {
        NoteSynthesizer baseSynth = PureSoundNote.getInstance();
        int depth = 10;
        NoteSynthesizer vibratoSynth = new VibratoNoteSynthesizer(baseSynth, depth, 10);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.F, 4), NoteValue.EIGHTH);
        double duration = 0.25;

        double[] vibratoSound = vibratoSynth.synthesize(note, 90, duration);

        for (double sample : vibratoSound) {
            assertTrue(sample >= -1.0 - depth && sample <= 1.0 + depth,
                    "The vibrato sound should stay within the expected amplitude bounds.");
        }
    }
}
