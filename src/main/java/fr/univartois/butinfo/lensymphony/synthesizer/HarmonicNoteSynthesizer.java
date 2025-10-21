/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * HarmonicNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public class HarmonicNoteSynthesizer extends NoteSynthesizerDecorator {
    
    /**
     * harmonicNb attribute - The number of harmonics a note have
     */
    private int harmonicNb; 
    
    /**
     * Create a new instance of NoteSynthesizerDecorator
     * @param synthesizer - the used synthesizer
     * @param harmonicNb - The number of harmonics
     */
    public HarmonicNoteSynthesizer(NoteSynthesizer synthesizer, int harmonicNb) {
        super(synthesizer);
        this.harmonicNb = harmonicNb;
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        
        double[] baseSyn = synthesizer.synthesize(note, tempo, volume);
        int duration = note.getDuration(tempo);
        int sample = (duration*SAMPLE_RATE)/1000;
        double[] harmonicSound = new double[sample];
        
        for (int i=0; i<sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            double sum = 0.0;
            
            for (int j=2; j<harmonicNb; j++) {
                sum += (Math.sin(2*Math.PI*j*note.getFrequency()*time))/Math.sqrt(j);
            }
            
            harmonicSound[i] = (volume/harmonicNb)*sum;
        }
        
        int minLength = Math.min(baseSyn.length, harmonicSound.length);
        
        for (int i=0; i<minLength; i++) {
            baseSyn[i] += harmonicSound[i];
        }
        
        return baseSyn;
    }

}

