/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;


/**
 * XylophoneNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

public class XylophoneNoteSynthesizer implements NoteSynthesizer {
        
    /**
     * The unique instance of the class
     */
    private static final XylophoneNoteSynthesizer INSTANCE = new XylophoneNoteSynthesizer();
    
    
    /**
     * N - The number of octaves
     */
    private static final int N = 5;
    
    /**
     * Constructor of the class
     */
    public XylophoneNoteSynthesizer() {
      // Empty constructor
    }
    
    /**
     * @return the only instance of the class
     */
    public static XylophoneNoteSynthesizer getInstance() {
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
            double sum = 0.0;
            
            for (int r=0; r<N-1; r++) {
                sum += Math.sin(2*Math.PI*Math.pow(2, r)*note.getFrequency()*time)*Math.exp(-2*r+1.0);
            }
            
            sinusSound[i] = volume*(Math.exp(-3*time)/N)*sum;
            
        }
        
        return sinusSound;
    }

}



