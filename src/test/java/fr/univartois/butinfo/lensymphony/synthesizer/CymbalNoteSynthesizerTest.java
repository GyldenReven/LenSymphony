/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.Rest;
import fr.univartois.butinfo.lensymphony.notes.SimpleNote;

/**
 * Le type CymbalNoteSynthesizer
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
@Testable
class CymbalNoteSynthesizerTest {
    
    /**
     * synthesizer - the instance that allows us to synthesize sound
     */
    private static CymbalNoteSynthesizer synthesizer;
    
    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static AbstractNoteFactory noteFactory;
    
    /**
     * Setting the note factory and the synthesizer
     */
    @BeforeAll
    static void set() {
        synthesizer = CymbalNoteSynthesizer.getInstance();
        noteFactory = ConcreteNoteFactory.getInstance();
    }
    
    /**
     * Testing the case of a synthesize rest
     */
    @Test
    void testRest() {
        /**
         * Creating the notes
         */
        Note rest = noteFactory.createRest(NoteValue.QUARTER);
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] restSound = synthesizer.synthesize(rest, tempo,  volume);
        double[] noteSound = synthesizer.synthesize(note, tempo,  volume);
        
        /**
         * Testing if the rest is null and have the good length
         */
        assertNotNull(restSound, "Even if it tries to synthesize a rest cymbalSound can't be null");
        assertEquals(restSound.length, noteSound.length);
        
        /**
         * Testing if the collections of a rest is all 0.0
         */
        for(int i = 0; i < restSound.length; i++) {
            assertEquals(0.0, restSound[i]);
        }
    }
    
    /**
     * Testing the values during the attack phase
     */
    @Test
    void testAttackPhase() {
        /**
         * Creating the note
         */
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] noteSound = synthesizer.synthesize(note, tempo,  volume); 
        
        /**
         * The values at the begining of the attack
         */
        double[] earlyAttack = Arrays.copyOfRange(noteSound, 0, 100);
        
        /**
         * The values at the end of the attack
         */
        double[] endAttack   = Arrays.copyOfRange(noteSound, 340, 440);
        

        /**
         * The average of the values at the begining of the attack
         */
        double avgEarlyAttack = Arrays.stream(earlyAttack).map(Math::abs).average().orElse(0.0);
        
        /**
         * The average of the values at the end of the attack
         */
        double avgEndAttack   = Arrays.stream(endAttack).map(Math::abs).average().orElse(0.0);
        
        /**
         * Testing if the values are actually increasing during the attack
         */
        assertTrue(avgEarlyAttack < avgEndAttack);   
    }
    
    /**
     * Testing the values during the decay phase
     */
    @Test
    void testDecayPhase() {
        /**
         * CReation f the note
         */
        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER);
        
        int tempo = 60;
        double volume = 1.0;
        
        double[] noteSound = synthesizer.synthesize(note, tempo,  volume); 
        
        /**
         * The values at the begining of the decay phase
         */
        double[] earlyDecay = Arrays.copyOfRange(noteSound, 441, 541);
        
        /**
         * The values at the end of the decay phase
         */
        double[] endDecay   = Arrays.copyOfRange(noteSound, 44000, 44099);

        /**
         * The average of the values at the begining of the decay phase
         */
        double avgEarlyDecay = Arrays.stream(earlyDecay).map(Math::abs).average().orElse(0.0);
        
        /**
         * The average of the values at the end of the decay phase
         */
        double avgEndDecay   = Arrays.stream(endDecay).map(Math::abs).average().orElse(0.0);
        
        /**
         * Testing if the values are actually decreasing during the decay phase
         */
        assertTrue(avgEarlyDecay > avgEndDecay);   
    }
    

}

