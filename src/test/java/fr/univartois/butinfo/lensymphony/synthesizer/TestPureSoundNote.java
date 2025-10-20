/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.*;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.SimpleNote;

/**
 * Le type TestPureSoundNote
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */

@Testable
class TestPureSoundNote {
    
    private static final double EPSILON = 1e-6;
    
    /**
     * Verify the lenth of the table
     */
    @Test
    void testSynthesizeLength() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 1);
        NoteSynthesizer synth = PureSoundNote.getInstance();
        Note note = new SimpleNote(pitch, NoteValue.QUARTER);
        int tempo = 120;
        double volume = 1.0;

        double[] samples = synth.synthesize(note, tempo, volume);

        double duration = 60.0 / tempo;
        int expectedLength = (int) (duration * NoteSynthesizer.SAMPLE_RATE);

        assertEquals(expectedLength, samples.length, "The array length must match the duration in samples");
    }

    /**
     * Verify the volume of each sample
     */
    @Test
    void testSynthesizeVolumeMaxAmplitude() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 1);
        NoteSynthesizer synth = PureSoundNote.getInstance();
        Note note = new SimpleNote(pitch, NoteValue.QUARTER);
        int tempo = 100;
        double volume = 0.75;

        double[] samples = synth.synthesize(note, tempo, volume);

        for (double sample : samples) {
            assertTrue(Math.abs(sample) <= volume + EPSILON, "Sample amplitude exceeds specified volume");
        }
    }

    /**
     * Verify if the first sample of the table is 0
     */
    @Test
    void testFirstSampleIsZero() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 1);
        NoteSynthesizer synth = PureSoundNote.getInstance();
        Note note = new SimpleNote(pitch, NoteValue.QUARTER);
        int tempo = 90;
        double volume = 1.0;
        
        double[] samples = synth.synthesize(note, tempo, volume);
        
        assertEquals(0.0, samples[0], EPSILON, "The first sample should be 0 (sin(0) = 0)");
    }

    /**
     * Verify if an specific sample is equal to its mathematic value
     */
    @Test
    void testSampleAtSpecificIndex() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 1);
        NoteSynthesizer synth = PureSoundNote.getInstance();
        Note note = new SimpleNote(pitch, NoteValue.QUARTER);
        int tempo = 60;
        double volume = 1.0;

        double[] samples = synth.synthesize(note, tempo, volume);

        int index = 1000;
        double t = index / (double) NoteSynthesizer.SAMPLE_RATE;
        double expected = volume * Math.sin(2 * Math.PI * note.getFrequency() * t);

        assertEquals(expected, samples[index], EPSILON, "Incorrect sample value at index " + index);
    }
}

