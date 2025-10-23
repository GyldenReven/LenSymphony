/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;


/**
 * Le type TimpaniNoteSynthesizer
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class TimpaniNoteSynthesizer implements NoteSynthesizer {
    /**
     * INSTANCE attribute of TimpaniNoteSynthesizer
     */
    private static final TimpaniNoteSynthesizer INSTANCE = new TimpaniNoteSynthesizer();
    
    /**
     * Create a new instance of TimpaniNoteSynthesizer.
     */
    public TimpaniNoteSynthesizer() {
        super();
    }

    /**
     * @return : the instance of the timpani singleton
     */
    public static TimpaniNoteSynthesizer getInstance() {
        return INSTANCE;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int sample = (duration * SAMPLE_RATE) / 1000;
        double[] sinusSound = new double[sample];
        if (note.getFrequency() != 0) {
            for (int i = 0; i < sample; i++) {
                double time = i / (double) SAMPLE_RATE;
                double frequency = note.getFrequency() + (time * (0.6*note.getFrequency()- note.getFrequency())) / duration;

                sinusSound[i] = volume * Math.exp(-5 * time)
                                * Math.sin(2 * Math.PI * frequency * time);
            }
        }
        return sinusSound;
    }
}

