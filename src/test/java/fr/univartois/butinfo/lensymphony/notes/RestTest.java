/**public 
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

/**
 * The RestTest class tests the Rest class
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */

@Testable
class RestTest {
    /**
     * Test the duration of the 
     */
    @Test
    void testGetDuration_EighthNote_At60BPM() {
        // Arrange : 1/8 note at 60 BPM = (4 * 60000 / 60) * 0.125 = 500 ms
        NoteValue value = NoteValue.EIGHTH;
        Rest rest = new Rest(value);
        int tempo = 60;

        // Act
        int duration = rest.getDuration(tempo);

        // Assert
        assertEquals(500, duration, "Une croche à 60 BPM devrait durer 500 ms.");
    }

}

