package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.musicscore.MusicScore;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.staff.Instruments;
import fr.univartois.butinfo.lensymphony.staff.Staff;

/**
 * MultipleTrackSynthesizerTest test MultipleTrackSynthesizer
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
class MultipleTrackSynthesizerTest {

    private MultipleTrackSynthesizer multiSynth;
    private Note noteA4;
    private Note noteC4;

    @BeforeEach
    void setUp() {
        multiSynth = new MultipleTrackSynthesizer();
        
        AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();
        noteA4 = noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.EIGHTH);
        noteC4 = noteFactory.createNote(NotePitch.of(PitchClass.C, 4), NoteValue.EIGHTH);
    }

    @Test
    void testSingleSimpleSynthesizer() {
        MusicSynthesizer simpleSynth = new SimpleMusicSynthesizer(120, List.of(noteA4), PureSoundNote.getInstance(),0.5);
        multiSynth.add(simpleSynth);

        multiSynth.synthesize();

        double[] result = multiSynth.getSamples();
        assertNotNull(result, "Samples should not be null");
        assertTrue(result.length > 0, "There should be samples");
    }

    @Test
    void testTwoSimpleSynthesizersCombinedAndNormalized() {
        MusicSynthesizer synth1 = new SimpleMusicSynthesizer(120, List.of(noteA4), PureSoundNote.getInstance(),0.5);
        MusicSynthesizer synth2 = new SimpleMusicSynthesizer(120, List.of(noteC4), PureSoundNote.getInstance(),0.5);

        multiSynth.add(synth1);
        multiSynth.add(synth2);

        multiSynth.synthesize();

        double[] result = multiSynth.getSamples();
        double[] s1Samples = synth1.getSamples();
        double[] s2Samples = synth2.getSamples();

        int minLength = Math.min(s1Samples.length, s2Samples.length);
        assertEquals(minLength, result.length, "Result length should match shortest input");

        for (int i = 0; i < result.length; i++) {
            double expected = (s1Samples[i] + s2Samples[i]) / 2;
            assertEquals(expected, result[i], 1e-6, "Samples should be normalized average");
        }
    }

    @Test
    void testNoSynthesizerReturnsEmpty() {
        multiSynth.synthesize();
        double[] result = multiSynth.getSamples();

        assertNotNull(result);
        assertEquals(0, result.length, "No synthesizers should produce empty output");
    }
    
    @Test
    void testCreateFromScore() {
        Staff staff1 = new Staff(List.of(noteA4), Instruments.KAZOO);
        Staff staff2 = new Staff(List.of(noteC4), Instruments.KAZOO);

        MusicScore score = new MusicScore(List.of(staff1, staff2), 100);

        MultipleTrackSynthesizer multiSynth = MultipleTrackSynthesizer.createFromScore(score);

        assertNotNull(multiSynth, "The synthesizer should not be null");

        // Synthesize and check result
        multiSynth.synthesize();
        double[] samples = multiSynth.getSamples();

        assertNotNull(samples);
        assertTrue(samples.length > 0, "Samples should not be empty");
    }
}
 