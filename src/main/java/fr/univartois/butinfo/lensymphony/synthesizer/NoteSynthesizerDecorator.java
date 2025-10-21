/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Le type NoteSynthesizerDecorator
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public abstract class NoteSynthesizerDecorator implements NoteSynthesizer {
    
    /**
     * The synthesizer of the note
     */
    protected NoteSynthesizer synthesizer;
    
    /**
     * Create a new instance of NoteSynthesizerDecorator
     * @param synthesizer - The used synthesizer
     */
    NoteSynthesizerDecorator(NoteSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        return synthesizer.synthesize(note, tempo, volume);
    }
    
}

