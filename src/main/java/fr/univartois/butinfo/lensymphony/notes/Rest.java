/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

/**
 * The Rest type represents a rest, with a duration
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class Rest implements Note {

    /**
     * The value of the Rest
     */
    private NoteValue value;

    /**
     * Create a new instance of rest using the value of the rest
     * 
     * @param value : The value of the rest
     */
    public Rest(NoteValue value) {
        this.value = value;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.notes.Note#getFrequency()
     */
    @Override
    public double getFrequency() {
        return 0;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.notes.Note#getDuration(int)
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }
}
