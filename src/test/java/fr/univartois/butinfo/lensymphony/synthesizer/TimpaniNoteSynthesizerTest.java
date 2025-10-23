/**
 * This file is part of the lensymphony project.
 *
 * (c) 2025 simon.cohet
 * All rights reserved.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

/**
 * The type {@code TimpaniNoteSynthesizerTest}.
 * <p>
 * This test class verifies the behavior of the {@link TimpaniNoteSynthesizer} singleton.
 * Unlike the bass drum, the timpani sound frequency depends on the pitch of the played note.
 * The synthesis formula should therefore use the note’s frequency as the starting frequency (fStart)
 * and about 60% of that frequency as the ending frequency (fEnd).
 * </p>
 *
 * <p>
 * The tests ensure:
 * <ul>
 *     <li>The singleton pattern is correctly implemented</li>
 *     <li>The synthesized waveform is valid (non-null, finite samples)</li>
 *     <li>The amplitude remains within the expected volume range</li>
 *     <li>The sound amplitude decreases over time (decay effect)</li>
 *     <li>Different notes produce distinct frequency characteristics</li>
 * </ul>
 * </p>
 *
 * @author simon.cohet
 * @version 0.1.0
 */
@Testable
class TimpaniNoteSynthesizerTest {

    /**
     * noteFactory - the instance that allows us to create musical notes.
     */
    private static final AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Test that getInstance() always returns the same object (singleton pattern).
     */
    @Test
    void testSingletonInstance() {
        TimpaniNoteSynthesizer instance1 = TimpaniNoteSynthesizer.getInstance();
        TimpaniNoteSynthesizer instance2 = TimpaniNoteSynthesizer.getInstance();
        assertSame(instance1, instance2, "getInstance() should always return the same singleton instance.");
    }

    /**
     * Test that the synthesized sound is not null and has a valid length.
     */
    @Test
    void testSynthesizeProducesValidOutput() {
        TimpaniNoteSynthesizer synth = TimpaniNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.C, 3), NoteValue.QUARTER);

        double[] sound = synth.synthesize(note, 100, 0.8);

        assertNotNull(sound, "The synthesized sound array should not be null.");
        assertTrue(sound.length > 0, "The synthesized sound array should contain at least one sample.");

        for (double sample : sound) {
            assertFalse(Double.isNaN(sample), "Samples should not be NaN.");
            assertFalse(Double.isInfinite(sample), "Samples should not be infinite.");
        }
    }

    /**
     * Test that the amplitude of the sound remains within the expected volume range.
     */
    @Test
    void testAmplitudeWithinVolumeRange() {
        TimpaniNoteSynthesizer synth = TimpaniNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.F, 2), NoteValue.QUARTER);

        double volume = 0.5;
        double[] sound = synth.synthesize(note, 120, volume);

        for (double sample : sound) {
            assertTrue(sample <= volume + 0.01 && sample >= -volume - 0.01,
                    "Samples must remain within [-volume, +volume].");
        }
    }

    /**
     * Test that the sound amplitude decreases over time (exponential decay).
     */
    @Test
    void testAmplitudeDecayOverTime() {
        TimpaniNoteSynthesizer synth = TimpaniNoteSynthesizer.getInstance();
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.G, 2), NoteValue.HALF);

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

    /**
     * Test that different note pitches generate different frequency patterns.
     * Since timpani frequency depends on the played note, the resulting waveform
     * for two different pitches should not be identical.
     */
    @Test
    void testDifferentNotesProduceDifferentFrequencies() {
        TimpaniNoteSynthesizer synth = TimpaniNoteSynthesizer.getInstance();
        Note lowNote = noteFactory.createNote(NotePitch.of(PitchClass.C, 2), NoteValue.QUARTER);
        Note highNote = noteFactory.createNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);

        double[] lowSound = synth.synthesize(lowNote, 100, 0.8);
        double[] highSound = synth.synthesize(highNote, 100, 0.8);

        assertNotNull(lowSound);
        assertNotNull(highSound);
        assertEquals(lowSound.length, highSound.length, "Waveform arrays should have the same length.");

        // Check that the two waveforms are not identical (indicating different frequencies)
        boolean identical = true;
        for (int i = 0; i < lowSound.length; i++) {
            if (Math.abs(lowSound[i] - highSound[i]) > 1e-6) {
                identical = false;
                break;
            }
        }

        assertFalse(identical, "Different notes should produce different frequency characteristics.");
    }
}
