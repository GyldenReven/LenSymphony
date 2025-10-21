/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.staff;

import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundNote;

/**
 * Le type Instruments
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public enum Instruments {
    /**
     * INSTRUMENT - The only instrument we have for now
     */
    KAZOO(PureSoundNote.getInstance());
    
    /**
     * The synthesizer of the instrument
     */
    private final NoteSynthesizer synthesizer;
    
    /**
     * Constructor for the instrument
     * @param synthesizer - the synthesizer of the instrument
     */
    private Instruments(NoteSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }
    
    /**
     * @return the synthesizer of the instrument
     */
    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }
}

