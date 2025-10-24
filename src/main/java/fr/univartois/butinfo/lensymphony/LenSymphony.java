/**
 * LenSymphony - A simple music synthesizer library developed in Lens, France.
 * Copyright (c) 2025 Romain Wallon - Université d'Artois.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE
 * USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import fr.univartois.butinfo.lensymphony.musicscore.MusicScore;
import fr.univartois.butinfo.lensymphony.musicxml.MusicXMLSaxParser;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.ConcreteNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.TransposedNoteFactory;
import fr.univartois.butinfo.lensymphony.staff.Instruments;
import fr.univartois.butinfo.lensymphony.staff.Staff;
import fr.univartois.butinfo.lensymphony.synthesizer.MultipleTrackSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;

/**
 * The LenSymphony class provides a simple application to synthesize and play music from a
 * MusicXML file.
 * This file must be provided as a command line argument to the application.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class LenSymphony {

    /**
     * The note factory used to create notes.
     */
    private static AbstractNoteFactory noteFactory = new TransposedNoteFactory(0);

    /**
     * Disables instantiation.
     */
    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * The main method of the application.
     *
     * @param args The command line arguments, which must contain exactly the path to the
     *        MusicXML file to play.
     *
     * @throws Exception If any error occurs.
     */
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            // The command line is invalid.
            throw new IllegalArgumentException("MusicXML file is required as single argument");
        }

        // Creating the SAX parser.
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();

        // Parsing the MusicXML file.
        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(new File(args[0]), handler);

        // Creating a musical score from the parsed data.
        
        Map<String, List<Note>> parts = handler.getParts();
        List<Staff> staffs = new ArrayList<>(); 
        int i = 0;
        for (Map.Entry<String, List<Note>> entry : parts.entrySet()) {
            List<Note> notes = entry.getValue();
<<<<<<< HEAD
            if(i%4 == 0) {
=======
            if(i%6 <= 1) {
>>>>>>> 4fbb536e0f39d22f33af10a8cb4a4cf826e3648e
                staffs.add(new Staff(notes, Instruments.XYLOPHONE));
            }
            else if (i%6 == 2) {
                staffs.add(new Staff(notes, Instruments.TRIANGLE));
            }
            else if (i%6 == 3) {
                staffs.add(new Staff(notes, Instruments.SNARE));
            }
            else if (i%6 == 4) {
                staffs.add(new Staff(notes, Instruments.BASS_DRUM));
            } else {
                staffs.add(new Staff(notes, Instruments.CYMBAL));
            }
            i++;   
        }
        
        MusicScore score = new MusicScore(staffs, handler.getTempo());

        // Synthesizing and playing the music.
        MusicSynthesizer musicSynthetizer = MultipleTrackSynthesizer.createFromScore(score);
        musicSynthetizer.synthesize();
        musicSynthetizer.play();
    }

}
