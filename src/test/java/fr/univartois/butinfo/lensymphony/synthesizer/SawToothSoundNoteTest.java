/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

/**
 * Le type TriangularSoundNoteTest
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
@Testable
class SawToothSoundNoteTest {
    /**
     * synthesizer - the instance that allows us to synthesize sound with a triangular sound wave
     */
    private static SawToothSoundNote sawToothSynthesizer;
    
    /**
     * synthesizer - the instance that allows us to synthesize sound
     */
    private static PureSoundNote pureSynthesizer;
    
    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static AbstractNoteFactory noteFactory;
    
    /**
     * Setting the note factory and the synthesizer
     */
    @BeforeAll
    static void set() {
        sawToothSynthesizer = SawToothSoundNote.getInstance();
        pureSynthesizer = PureSoundNote.getInstance();
        noteFactory = ConcreteNoteFactory.getInstance();
    }
    
    /**
     * Testing the length of the collection and the first element value
     */
    @Test
    void testLengthAndFirstElement() {
        /**
         * Creating the notes
         */
        Note sawToothNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        Note pureNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] sawToothSound = sawToothSynthesizer.synthesize(sawToothNote, tempo,  volume);
        double[] pureSound = pureSynthesizer.synthesize(pureNote, tempo,  volume);
        
        assertEquals(sawToothSound.length, pureSound.length);
        assertEquals(0.0, sawToothSound[0]);
    }
    
    /**
     * Testing the values of the elements
     */
    @Test
    void testMaxMinA() {
        Note sawToothNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] sawToothSound = sawToothSynthesizer.synthesize(sawToothNote, tempo,  volume);
        
        /**
         * Testing if the values stays in the bounds here 1 and -1 because of volume
         */
        for(int i = 0; i < sawToothSound.length; i++) {
            assertTrue(sawToothSound[i] <= 1 && sawToothSound[i] >= -1);
        } 
    }
}

