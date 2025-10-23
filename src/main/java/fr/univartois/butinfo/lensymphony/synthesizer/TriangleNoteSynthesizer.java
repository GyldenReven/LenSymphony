/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * TriangleNoteSynthesizer synthesize the sound of a triangle
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class TriangleNoteSynthesizer implements NoteSynthesizer {
    /**
     * The only instance allowed of TriangleNoteSynthesizer
     */
    private static final TriangleNoteSynthesizer INSTANCE = new TriangleNoteSynthesizer();

    /**
     * Create a new instance of TriangleNoteSynthesizer.
     */
    private TriangleNoteSynthesizer() {
    }

    /**
     * Return the instance of TriangleNoteSynthesizer
     * @return the instance of TriangleNoteSynthesizer
     */
    public static TriangleNoteSynthesizer getInstance() {
        return INSTANCE;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.
     * univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int sample = (duration * SAMPLE_RATE) / 1000;
        double[] sinusSound = new double[sample];
        for (int i = 0; i < sample; i++) {
            double time = i / (double) SAMPLE_RATE;
            sinusSound[i] = 0;
            if (note.getFrequency() != 0) {
                for (int j = 1; j < 7; j++) {
                    sinusSound[i] += Math.exp(-5 * (0.5 + 0.3 * j))
                                     * Math.sin(4 * Math.PI * (1800 + 800 * j) * time);
                }
            }
        }
        return sinusSound;
    }

}
