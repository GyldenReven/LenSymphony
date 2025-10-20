/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * PureSoundNote type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public class PureSoundNote implements NoteSynthesizer {
    
    /**
     * The unique instance of the class
     */
    private static final PureSoundNote INSTANCE = new PureSoundNote();
    
    /**
     * Constructor of the class
     */
    private PureSoundNote() {
        
    }
    
    /**
     * @return the only instance of the class
     */
    public static PureSoundNote getInstance() {
        return INSTANCE; 
    }
    
    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int sample = (duration*SAMPLE_RATE)/1000;
        double[] sinusSound = new double[sample];
        for (int i=0; i<sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            sinusSound[i] = volume*Math.sin(2*Math.PI*note.getFrequency()*time);
        }
        return sinusSound;
    }

}

