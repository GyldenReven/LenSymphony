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

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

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
    private static AbstractNoteFactory noteFactory = ConcreteNoteFactory.getInstance();

    /**
     * Disables instantiation.
     */
    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * Create the options that will be used in the commandline
     * 
     * @return Options - the options that will be used in the commandline
     */
    private static Options createOptions() {
        // create Options object
        Options options = new Options();

        Option input = new Option("i", "input", true, "allow to specify the input file");
        input.setArgName("file");
        input.setRequired(true);
        options.addOption(input);

        Option output = new Option("o", "output", true, "allow to specify an output file (optional)");
        output.setArgName("file");
        options.addOption(output);
        
        Option play = new Option("p", "play", false, "allow to play the file in real time");
        options.addOption(play);
        
        Option voice = new Option("v", "voice", true, "allow to specify the instrument used to play a given voice");
        output.setArgName("id:instrument");
        options.addOption(voice);
        
        Option transposition = new Option("t", "transposition", true, "allow to specify the transposition of the score");
        transposition.setArgName("int");
        options.addOption(transposition);
        
        return options;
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
        // create the parser
        CommandLineParser parser = new DefaultParser();
        try {
            // parse the command line arguments
            CommandLine line = parser.parse(createOptions(), args);

            // change the trasposition if the argument is given
            if (line.hasOption("transposition")) {
                noteFactory = new TransposedNoteFactory(Integer.parseInt(line.getOptionValue("transposition")));
            }
            
            // Creating the SAX parser.
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            // Parsing the MusicXML file.
            MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
            saxParser.parse(new File(line.getOptionValue("input")), handler);

            // Creating a musical score from the parsed data.

            Map<String, List<Note>> parts = handler.getParts();
            List<Staff> staffs = new ArrayList<>();

            String[] voices = line.getOptionValues("voice");
            for (String voice : voices) {
                String[] v = voice.split(":");
                if (v.length != 2) {
                    throw new IllegalArgumentException("Error : voices should be of form id:instrument");
                }
                staffs.add(new Staff(parts.get(v[0]), Instruments.valueOf(v[1].toUpperCase())));
            }
            
            MusicScore score = new MusicScore(staffs, handler.getTempo());

            // Synthesizing and playing the music.
            MusicSynthesizer musicSynthetizer = MultipleTrackSynthesizer.createFromScore(score);
            musicSynthetizer.synthesize();
            
            if (line.hasOption("output")) {
                musicSynthetizer.save(line.getOptionValue("output"));
            }
            
            if (line.hasOption("play")) {
                musicSynthetizer.play();                
            }
        }
        catch (ParseException exp) {
            // oops, something went wrong
            System.err.println("Parsing failed.  Reason: " + exp.getMessage());
        }
    }

}
