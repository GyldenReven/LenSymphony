/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 adam.delettre
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.musicscore;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.staff.Instruments;
import fr.univartois.butinfo.lensymphony.staff.Staff;

/**
 * Le type MusicScoreTest
 *
 * @author adam.delettre
 *
 * @version 0.1.0
 */
class MusicScoreTest {
    
    /**
     * A MusicScore attribute
     */
    private MusicScore musicScore;
    
    /**
     * A Staff attribute
     */
    private Staff staff1;
    
    /**
     * A Staff attribute
     */
    private Staff staff2;
    
    /**
     * A list of staves
     */
    private List<Staff> staves;
    
    /**
     * The tempo represented by an int
     */
    private int tempo = 120;
    
    /**
     * Setting the used attributes
     */
    @BeforeEach
    void set() {
        staff1 = new Staff(Instruments.KAZOO);
        staff2 = new Staff(Instruments.KAZOO);
        staves = new ArrayList<>();
        staves.add(staff1);
        musicScore = new MusicScore(staves, tempo);
    }
    
    /**
     * Testing the creation of an instance of musicScore
     */
    @Test
    void testMusicScoreCreation() {
        assertNotNull(musicScore);
    }
    
    /**
     * Testing the tempo of the MusicScore instance
     */
    @Test
    void testGetTempo() {
        assertEquals(musicScore.getTempo(), tempo);
    }
    
    /**
     * Testing the iterator and the adding of a staff
     */
    @Test
    void testAddStaffandIterator() {
        musicScore.addStaff(staff2);
        
        Iterator<Staff> iterator = musicScore.iterator();
        
        assertTrue(iterator.hasNext());
        assertEquals(staff1, iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(staff2, iterator.next());

        assertFalse(iterator.hasNext());
    }
    
    
    
    
    
    
    
    

}

