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

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

/**
 * Le type AdsrNoteSynthesizerTest
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
class AdsrNoteSynthesizerTest {
    
    /**
     * noteFactory - the instance that allows us to create notes
     */
    private static AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();
    
    /**
     * represents the duration of the attack phase in seconds
     */
    private double a = 0.25;
    
    /**
     * represents the duration of the decay phase in seconds
     */
    private double d = 0.25;
    
    /**
     * represents the duration of the sustain phase in seconds
     */
    private double s = 0.25;
    
    /**
     * represents the duration of the release phase in seconds
     */
    private double r = 0.25;
    
    /**
     * represents the number of attack samples
     */
    private int nbOfAttackSamples = (int) (a * 44100);
    
    /**
     * represents the number of decay samples
     */
    private int nbOfDecaySamples = (int) (d * 44100);
    
    /**
     * represents the number of sustain samples
     */
    private int nbOfSustainSamples = (int) (s * 44100);
    
    /**
     * represents the number of release samples
     */
    private int nbOfReleaseSamples = (int) (r * 44100); 
    
    /**
     * Testing the creation and the length of the adsr affected note
     */
    @Test
    void testClassicAdsrLengthAndNotNull() {
        NoteSynthesizer classicSynth = PureSoundNote.getInstance();
        NoteSynthesizer adsrSynth = new AdsrNoteSynthesizer (classicSynth, a, d, s, r);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double volume = 1.0;

        double[] classicSound = classicSynth.synthesize(note, 60,  volume);
        double[] adsrSound = adsrSynth.synthesize(note, 60, volume);
        
        assertNotNull(adsrSound);
        assertEquals(classicSound.length, adsrSound.length);
    }
    
    /**
     * Testing the values during the attack phase
     */
    @Test
    void testAttackPhase() {
        /**
         * Creation of the note
         */
        NoteSynthesizer classicSynth = PureSoundNote.getInstance();
        NoteSynthesizer adsrSynth = new AdsrNoteSynthesizer (classicSynth, a, d, s, r);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double volume = 1.0;

        double[] adsrSound = adsrSynth.synthesize(note, 60, volume);
        
        /**
         * A value in the begining of the attack phase
         */
        double startAttack = adsrSound[4];
        
        /**
         * A value in the end of the attack phase
         */
        double endAttack = adsrSound[nbOfAttackSamples - 5];
        
        /**
         * Testing if the first value is 0.0
         */
        assertEquals(0.0, adsrSound[0]);
        
        /**
         * The bounds in which startAttack should be we get those by taking the max and min value of the 100 first values of the attack phase.
         */
        double littleMinLimit = -0.007976170923141918;
        double littleMaxLimit = 0.005721054186032776;
        
        assertTrue(startAttack >= littleMinLimit && startAttack <= littleMaxLimit);
        
        /**
         * The bounds in which endAttack should be we get those by taking the max and min value of the 100 last values of the attack phase.
         */
        double bigMinLimit = -0.997075401962847;
        double bigMaxLimit = 0.995206060478435;
        
        assertTrue(endAttack >= bigMinLimit && endAttack <= bigMaxLimit);
    }
    
    /**
     * Testing the values during the decay phase
     */
    @Test
    void testDecayPhase() {
        /**
         * Creation of the note
         */
        NoteSynthesizer classicSynth = PureSoundNote.getInstance();
        NoteSynthesizer adsrSynth = new AdsrNoteSynthesizer (classicSynth, a, d, s, r);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double volume = 1.0;

        double[] adsrSound = adsrSynth.synthesize(note, 60, volume);
        
        /**
         * A value in the begining of the decay phase
         */
        double startDecay = adsrSound[nbOfAttackSamples + 5];
        
        /**
         * A value in the end of the attack phase
         */
        double endDecay = adsrSound[nbOfAttackSamples + nbOfDecaySamples - 5];
        
        /**
         * The bounds in which startDecay should be we get those by taking the max and min value of the 100 first values of the decay phase.
         */
        double bigMinLimit = -0.9960665735916278;
        double bigMaxLimit = 0.9973696714013085;
        
        assertTrue(startDecay >= bigMinLimit && startDecay <= bigMaxLimit);
        
        
        /**
         * The bounds in which endDecay should be we get those by taking the max and min value of the 100 last values of the decay phase.
         */
        double littleMinLimit = -0.254029665491933;
        double littleMaxLimit = 0.255803958952699;
        
        assertTrue(endDecay >= littleMinLimit && endDecay <= littleMaxLimit);
    }
    
    /**
     * Testing the values during the sustain phase
     */
    @Test
    void testSustainPhase() {
        /**
         * Creation of the note
         */
        NoteSynthesizer classicSynth = PureSoundNote.getInstance();
        NoteSynthesizer adsrSynth = new AdsrNoteSynthesizer (classicSynth, a, d, s, r);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double volume = 1.0;

        double[] adsrSound = adsrSynth.synthesize(note, 60, volume);
        
        /**
         * A value in the beginning of the sustain phase
         */
        double startSustain = adsrSound[nbOfAttackSamples + nbOfDecaySamples + 5];
        
        /**
         * A value in the mid of the sustain phase
         */
        double midSustain = adsrSound[nbOfAttackSamples + nbOfDecaySamples + (nbOfSustainSamples / 2)];
        /**
         * A value in the end of the sustain phase
         */
        double endSustain = adsrSound[nbOfAttackSamples + nbOfDecaySamples + nbOfSustainSamples - 5];
        
        /**
         * The bounds in which all values of the sustain phase should be we get those by taking the max and min value of the sustain phase.
         */
        double minLimit = -0.25;
        double maxLimit = 0.25;
        
        assertTrue(startSustain >= minLimit && startSustain <= maxLimit);
        assertTrue(midSustain >= minLimit && midSustain <= maxLimit);
        assertTrue(endSustain >= minLimit && endSustain <= maxLimit);
    }
    
    /**
     * Testing the values during the release phase
     */
    @Test
    void testReleasePhase() {
        /**
         * Creation of the note
         */
        NoteSynthesizer classicSynth = PureSoundNote.getInstance();
        NoteSynthesizer adsrSynth = new AdsrNoteSynthesizer (classicSynth, a, d, s, r);

        Note note = noteFactory.createNote(NotePitch.of(PitchClass.A, 5), NoteValue.QUARTER); 
        double volume = 1.0;

        double[] adsrSound = adsrSynth.synthesize(note, 60, volume);
        
        /**
         * A value in the beginning of the release phase
         */
        double startRelease = adsrSound[nbOfAttackSamples + nbOfDecaySamples + nbOfSustainSamples + 5];
        /**
         * A value in the end of the release phase
         */
        double endRelease = adsrSound[nbOfAttackSamples + nbOfDecaySamples + nbOfSustainSamples + nbOfReleaseSamples - 5];
        
        /**
         * The bounds in which startRelease should be we get those by taking the max and min value of the 100 first values of the release phase.
         */
        double bigMinLimit = -0.25;
        double bigMaxLimit = 0.25;
        
        assertTrue(startRelease >= bigMinLimit && startRelease <= bigMaxLimit);
        
        /**
         * The bounds in which endRelease should be we get those by taking the max and min value of the 100 last values of the release phase.
         */
        double littleMinLimit = -0.00032898280862232705;
        double littleMaxLimit = 0.00199404273078547;
        
        assertTrue(endRelease >= littleMinLimit && endRelease <= littleMaxLimit);
    }

}

