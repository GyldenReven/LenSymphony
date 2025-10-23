/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.Rest;

import java.util.Random;


/**
 * Le type CymbalNoteSynthesizer
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
public class CymbalNoteSynthesizer implements NoteSynthesizer {
    
    /**
     * The duration in seconds of the attack phase of a cymbal
     */
    public static final double A = 0.01;
    
    /**
     * The duration in seconds of the decay phase of a cymbal
     */
    public static final double D = 0.2;
    
    /**
     * The unique instance of the class
     */
    private static final CymbalNoteSynthesizer INSTANCE = new CymbalNoteSynthesizer();
    
    /**
     * Constructor of the class
     */
    private CymbalNoteSynthesizer() {
        
    }
    
    /**
     * @return the only instance of the class
     */
    public static CymbalNoteSynthesizer getInstance() {
        return INSTANCE; 
    }
    
    /**
     * Random attribute used in the formulas
     */
    private Random rand = new Random();
    
    
    

    /**
     * Create a collection of volumes for the note
     * @param note - the note we are creating the collection for
     * @param tempo - the tempo at which the note is played
     * @param volume - the volume of the note
     * @return the collection of volumes of the note
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        
        int durationMs = note.getDuration(tempo);
        int samplesNb = (durationMs * SAMPLE_RATE) / 1000;
        
        double[] samples = new double[samplesNb];
        
        if(note.getFrequency() == 0.0) {
            for(int i = 0; i < samplesNb; i++) {
                samples[i] = 0.0;
            }
        }
        else {
            for (int i = 0; i < samplesNb; i++) {
                double t = i / (double) SAMPLE_RATE;
                double e;
                if(t < A) {
                    e = t / A;
                }
                else {
                    e = Math.exp((A - t) / D);
                }
                samples[i] = volume * e * rand.nextDouble(-1, 1) * Math.sin(4000 * Math.PI * t);
            }  
        }
        return samples; 
    }
}

