/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;


/**
 * The class DottedNote which multiply a note duration by 1.5
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
public class DottedNote implements Note{

    /**
     * the note not decorated
     */
    private Note note;
    
    /**
     * Create a new instance of DottedNote.
     * @param note : a Note that will be decorated 
     */
    public DottedNote(Note note) {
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
     * @return The duration times 1.5 of this note, in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        return (int) Math.round(note.getDuration(tempo)*1.5);
    }
}