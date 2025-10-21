/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.musicscore;

import java.util.Iterator;
import java.util.List;

import fr.univartois.butinfo.lensymphony.staff.Staff;

/**
 * Le type MusicScore
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
public class MusicScore implements Iterable<Staff> {
    
    /**
     * Represents the list of staves composing the music score
     */
    private List<Staff> staffList;
    
    /**
     * Represents the tempo of the music score
     */
    private int tempo;
    
    
    /**
     * Create a new instance of MusicScore.
     * 
     * @param staffList : List of staves composing the music score
     * @param tempo : Tempo of the music score
     * 
     */
    public MusicScore(List<Staff> staffList, int tempo) {
        this.staffList = staffList;
        this.tempo = tempo;
    }
    
    /**
     * Gives the tempo of the music score. 
     *
     * @return The tempo of the music score.
     */
    public int getTempo() {
        return tempo;
    }
    
    @Override
    public Iterator<Staff> iterator() {
        return staffList.iterator();
    }
    
    /**
     * Add a note to the staff
     * 
     * @param staff : A staff (a list of notes)
     */
    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

}

