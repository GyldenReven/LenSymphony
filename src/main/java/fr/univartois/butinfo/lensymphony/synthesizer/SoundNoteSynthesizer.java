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
 * SoundNoteSynthesizer type
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public class SoundNoteSynthesizer extends NoteSynthesizerDecorator {
    
    /**
     * intensity - The intensity of the sound added
     */
    private double intensity;
    
    /**
     * random - A random number generator
     */
    private Random random = new Random();

    
    /**
     * Create a new instance of SoundNoteSynthesizer.
     * @param synthesizer - The used synthesizer
     * @param intensity - The intensity of the sound added
     */
    public SoundNoteSynthesizer(NoteSynthesizer synthesizer, double intensity) {
        super(synthesizer);
        this.intensity = intensity;
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] sound = super.synthesize(note, tempo, volume);
        double[] soundPrime = new double[sound.length];
        
        if (intensity <= 0) {
            return sound;
        }
        
        for (int i=0; i<sound.length; i++) {
            soundPrime[i] = sound[i] + random.nextDouble(-intensity, intensity);
        }
        
        return soundPrime;
    }
}

