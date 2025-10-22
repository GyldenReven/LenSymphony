/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;


/**
 * TestHarmonicNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
 

/**
 * TestHarmonicNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
class TestComplexHarmonicNoteSynthesizer {
    /**
     * The base synthetiser to test
     */
    NoteSynthesizer baseSynth;
    /**
     * The decorated synthetiser to test
     */
    NoteSynthesizer decoratedSynth;
    
    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance(); 
    /**
     * Try if a decorated sound is different from a pure sound
     */
    @Test
    void testDecoratedSoundIsDifferentFromBase() {
        baseSynth = PureSoundNote.getInstance();
        decoratedSynth = new ComplexHarmonicNoteSynthesizer(baseSynth, 15, i -> i, (i, t) -> (1.0 / Math.sqrt(i)));
        
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double duration = 1.0;

        double[] baseSound = baseSynth.synthesize(note, 100,  duration);
        double[] decoratedSound = decoratedSynth.synthesize(note, 100, duration);

        assertEquals(baseSound.length, decoratedSound.length);

        boolean isDifferent = false;
        for (int i = 0; i < baseSound.length; i++) {
            if (Math.abs(baseSound[i] - decoratedSound[i]) > 1e-6) {
                isDifferent = true;
                break;
            }
        }

        assertTrue(isDifferent, "The decorated sound should be different from the base sound");
    }

    /**
     * Try if no harmonics in the request give the same sound as a pure note
     */
    @Test
    void testNoHarmonicsProducesSameSound() {
        baseSynth = PureSoundNote.getInstance();
        decoratedSynth = new ComplexHarmonicNoteSynthesizer(baseSynth, 2, i -> i, (i, t) -> (1.0 / Math.sqrt(i)));
        
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double duration = 0.5;

        double[] baseSound = baseSynth.synthesize(note, 100, duration);
        double[] decoratedSound = decoratedSynth.synthesize(note, 100, duration);

        assertArrayEquals(baseSound, decoratedSound, 1e-6, "Without harmonics, the sound should be identical");
    }
}


