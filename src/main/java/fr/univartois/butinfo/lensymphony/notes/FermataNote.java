/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;


/**
 * The class FermataNote which multiply a note duration by 2
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
public class FermataNote implements Note{

    /**
     * the note not decorated
     */
    private Note note;
    
    /**
     * Create a new instance of FermataNote.
     * @param note : a Note that will be decorated 
     */
    public FermataNote(Note note) {
        super();
        this.note = note;
    }
    /*
     * Gives the frequency of this note, as a frequency in Hertz (Hz).
     *
     * @return The frequency of this note.
     */
    @Override
    public double getFrequency() {
        return note.getFrequency();
    }
    /*
     * Gives the duration of this note in milliseconds, given a tempo in beats per
     * minute (BPM).
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The duration times 2 of this note, in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        return note.getDuration(tempo)*2;
    }
}