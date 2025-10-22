/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type AdsrNoteSynthesizer
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
public class AdsrNoteSynthesizer extends NoteSynthesizerDecorator {
    
    /**
     * represents the duration of the attack phase of the instrument in seconds
     */
    private double a;
    
    /**
     * represents the duration of the decay phase of the instrument in seconds
     */
    private double d;
    
    /**
     * represents the duration of the sustain phase of the instrument in seconds
     */
    private double s;
    
    /**
     * represents the duration of the release phase of the instrument in seconds
     */
    private double r;
    
    /**
     * Create a new instance of AdsrNoteSynthesizer
     * @param synthesizer - the used synthesizer
     * @param a - the duration of the attack phase
     * @param d - the duration of the decay phase
     * @param s - the duration of the sustain phase
     * @param r - the duration of the release phase
     */
    public AdsrNoteSynthesizer(NoteSynthesizer synthesizer, double a, double d, double s, double r) {
        super(synthesizer);
        this.a = a;
        this.d = d;
        this.s = s;
        this.r = r;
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
        
        double[] baseSyn = super.synthesize(note, tempo, volume);
        int durationMs = note.getDuration(tempo);
        int sample = (durationMs * SAMPLE_RATE) / 1000;
        double durationS = (double) durationMs / 1000;
        
        for(int i = 0; i < sample; i++) {
            double t = i / (double) SAMPLE_RATE;
            
            if(t >= 0 && t < a) {
                baseSyn[i] *= t / a;
            }
            else if(t >= a && t < a + d) {
                baseSyn[i] *= 1 - ((t - a) / d) * (1 - s);
            }
            else if(t >= a + d && t < durationS - r) {
                baseSyn[i] *= s;
            }
            else if(t >= durationS - r && t < durationS) {
                baseSyn[i] *= s * (1 - (t - (durationS - r)) / r);
            }
        }
        return baseSyn;
    }
}

