/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * BassDrumNoteSynthesizer type
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
public class BassDrumNoteSynthesizer implements NoteSynthesizer {

    /**
     * INSTANCE attribute of BassDrumNoteSynthesizer
     */
    private static final BassDrumNoteSynthesizer INSTANCE = new BassDrumNoteSynthesizer();

    /**
     * the start attribute: frequency of the start of the note
     */
    private int start = 60;

    /**
     * the end attribute: frequency of the end of the note
     */
    private int end = 40;

    /**
     * Create a new instance of BassDrumNoteSynthesizer.
     */
    public BassDrumNoteSynthesizer() {
        super();
    }

    /**
     * @return : the instance of the bass drum singleton
     */
    public static BassDrumNoteSynthesizer getInstance() {
        return INSTANCE;
    }

    /*
     * Computes the audio samples for a given note.
     *
     * @param note The note to synthesize.
     * 
     * @param tempo The tempo in beats per minute (BPM).
     * 
     * @param volume The volume level for the note (0.0 to 1.0).
     *
     * @return An array of audio sample representing the synthesized note.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int sample = (duration * SAMPLE_RATE) / 1000;
        double[] sinusSound = new double[sample];
        for (int i = 0; i < sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            double frequency = start + (time * (end - start)) / duration;
            if (note.getFrequency() != 0) {
                sinusSound[i] = volume * Math.exp(-5 * time)
                                * Math.sin(2 * Math.PI * frequency * time);
            } else {
                sinusSound[i] = 0;
            }
        }
        return sinusSound;
    }

}
