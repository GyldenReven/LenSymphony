/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Random;

import fr.univartois.butinfo.lensymphony.notes.Note;


/**
 * SnareNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public class SnareNoteSynthesizer implements NoteSynthesizer {
        
    /**
     * The unique instance of the class
     */
    private static final SnareNoteSynthesizer INSTANCE = new SnareNoteSynthesizer(0.01);
    
    /**
     * represents the duration of the attack phase of the instrument in seconds
     */
    private double a;
    
    /**
     * random - A random number generator
     */
    private Random random = new Random();
    
    /**
     * Constructor of the class
     * @param a - The duration of teh attack phase
     */
    public SnareNoteSynthesizer(double a) {
        this.a = a;
    }
    
    /**
     * @return the only instance of the class
     */
    public static SnareNoteSynthesizer getInstance() {
        return INSTANCE; 
    }
    
    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        
        int durationMs = note.getDuration(tempo);
        int sample = (durationMs * SAMPLE_RATE) / 1000;
        double[] sinusSound = new double[sample];
        
        if (note.getFrequency()==0) {
            return sinusSound;
        }
        
        for(int i = 0; i < sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            double env;
            if (time < a) {
                env = time/a;
            }
            else {
                env = Math.exp(15*(a-time));
            }
            sinusSound[i] = volume*env*random.nextDouble(-1, 1);
            
        }
        
        return sinusSound;
    }

}

