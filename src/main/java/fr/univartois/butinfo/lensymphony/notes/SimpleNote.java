/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 timothee.gros
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;


/**
 * Le type SimpleNote
 *
 * @author timothee.gros
 *
 * @version 0.1.0
 */
public class SimpleNote implements Note {

    /**
     * Represents the frequency of a note in Hertz
     */
    private NotePitch pitch;
    /**
     * Represents the duration of a note in milliseconds
     */
    private NoteValue value;
    /*
     * Gives the frequency of this note, as a frequency in Hertz (Hz).
     *
     * @return The frequency of this note.
     */
    @Override
    public double getFrequency() {
        return pitch.frequency();
    }
    /*
     * Gives the duration of this note in milliseconds, given a tempo in beats per
     * minute (BPM).
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The duration of this note, in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }
    /**
     * Create a new instance of SimpleNote.
     * @param pitch : frequency of a note in Hertz
     * @param value : duration of the note in milliseconds
     */
    public SimpleNote(NotePitch pitch, NoteValue value) {
        super();
        this.pitch = pitch;
        this.value = value;
    }
    
}

