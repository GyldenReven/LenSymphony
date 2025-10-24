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
class TriangularSoundNoteTest {
    /**
     * synthesizer - the instance that allows us to synthesize sound with a triangular sound wave
     */
    private static TriangularSoundNote triangleSynthesizer;
    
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
        triangleSynthesizer = TriangularSoundNote.getInstance();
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
        Note triangleNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        Note pureNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] triangleSound = triangleSynthesizer.synthesize(triangleNote, tempo,  volume);
        double[] pureSound = pureSynthesizer.synthesize(pureNote, tempo,  volume);
        
        assertEquals(triangleSound.length, pureSound.length);
        assertEquals(0.0, triangleSound[0]);
    }
    
    /**
     * Testing the values of the elements
     */
    @Test
    void testMaxMinA() {
        Note triangleNote = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] triangleSound = triangleSynthesizer.synthesize(triangleNote, tempo,  volume);
        
        /**
         * Testing if the values stays in the bounds here 1 and -1 because of volume
         */
        for(int i = 0; i < triangleSound.length; i++) {
            assertTrue(triangleSound[i] <= 1 && triangleSound[i] >= -1);
        } 
    }
}

