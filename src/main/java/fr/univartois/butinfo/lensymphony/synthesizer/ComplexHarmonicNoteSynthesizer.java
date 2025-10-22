/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.function.BiFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type ComplexHarmonicNoteSynthesize
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class ComplexHarmonicNoteSynthesizer extends NoteSynthesizerDecorator {
    /**
     * h(i) is the function determining the value of the i-th harmonic
     */
    private IntUnaryOperator h;
    /**
     * a(i, t) is the function determining the amplitued an an instant t
     */
    private BiFunction<Integer, Double, Double> a;
    /**
     * harmonicNb attribute - The number of harmonics a note have
     */
    private int harmonicNb; 
    
    /**
     * Create a new instance of NoteSynthesizerDecorator
     * @param synthesizer - the used synthesizer
     * @param harmonicNb - The number of harmonics
     * @param h - function determining the value of the i-th harmonic
     * @param a - function determining the amplitued an an instant t
     */
    public ComplexHarmonicNoteSynthesizer(NoteSynthesizer synthesizer, int harmonicNb, IntUnaryOperator h, BiFunction<Integer, Double, Double> a) {
        super(synthesizer);
        this.harmonicNb = harmonicNb;
        this.h = h;
        this.a = a;
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        
        double[] baseSyn = synthesizer.synthesize(note, tempo, volume);
        int duration = note.getDuration(tempo);
        int sample = (duration*SAMPLE_RATE)/1000;
        
        for (int i=0; i<sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            double sum = 0.0;
            
            for (int j=2; j<harmonicNb; j++) {
                sum += a.apply(j, time)*(Math.sin(2*Math.PI*h.applyAsInt(j)*note.getFrequency()*time));
            }
            
            baseSyn[i] += (volume / harmonicNb) * sum;
        }

        return baseSyn;
    }
}

