/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type TriangularSoundNote
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
public class TriangularSoundNote implements NoteSynthesizer {
    /**
     * The unique instance of the class
     */
    private static final TriangularSoundNote INSTANCE = new TriangularSoundNote();
    
    /**
     * Constructor of the class
     */
    private TriangularSoundNote() {
        
    }
    
    /**
     * @return the only instance of the class
     */
    public static TriangularSoundNote getInstance() {
        return INSTANCE; 
    }
    
    /**
     * Create a collection of volumes for the note
     * @param note - the note we are creating the collection for
     * @param tempo - the tempo at which the note is played
     * @param volume - the volume of the note
     * @return the collection of volumes of the note
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int durationMs = note.getDuration(tempo);
        int nbSamples = (durationMs * SAMPLE_RATE) / 1000;
        
        double[] samples = new double[nbSamples];
        for (int i = 0; i < nbSamples; i++) {
            double t = i / (double) SAMPLE_RATE;
            samples[i] = ((2 * volume) / Math.PI) * (Math.asin(Math.sin(2 * Math.PI * note.getFrequency() * t)));
        }
        return samples;
    }
    

}

