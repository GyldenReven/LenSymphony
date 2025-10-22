/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * VibratoNoteSynthesizer type
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
public class VibratoNoteSynthesizer extends NoteSynthesizerDecorator {
    
    /**
     * depth attribute - the degree of variation of the frequence
     */
    private int depth;
    
    /**
     * Create a new instance of VibratoNoteSynthesizer
     * @param synthesizer - the used synthesizer
     * @param depth - the degree of variation of the frequence
     */
    public VibratoNoteSynthesizer(NoteSynthesizer synthesizer, int depth) {
        super(synthesizer);
        this.depth = depth;
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        
        double[] baseSyn = synthesizer.synthesize(note, tempo, volume);
        int duration = note.getDuration(tempo);
        int sample = (duration*SAMPLE_RATE)/1000;
        
        for (int i = 0; i <sample ; i++) {
            double time = i / (double) SAMPLE_RATE;
            baseSyn[i] += depth*Math.sin(2*Math.PI*tempo*time);
        }     
        return baseSyn;
    }

}
