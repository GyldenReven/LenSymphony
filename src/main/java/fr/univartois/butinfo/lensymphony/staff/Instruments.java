/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 evan.lenglart
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.staff;

import fr.univartois.butinfo.lensymphony.synthesizer.AdsrNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.BassDrumNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexHarmonicNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.CymbalNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundNote;
import fr.univartois.butinfo.lensymphony.synthesizer.SawToothSoundNote;
import fr.univartois.butinfo.lensymphony.synthesizer.SnareNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SoundNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SquareSoundNote;
import fr.univartois.butinfo.lensymphony.synthesizer.TimpaniNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangleNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangularSoundNote;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoNoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.XylophoneNoteSynthesizer;

/**
 * Le type Instruments
 *
 * @author evan.lenglart
 *
 * @version 0.1.0
 */
public enum Instruments {
    /**
     * KAZOO - The first instrument using the pure sound synthesizer
     */
    KAZOO(PureSoundNote.getInstance()),
    /**
     * TROMBONE - The second instrument using an 16 harmonics based synthesizer
     */
    TROMBONE(new HarmonicNoteSynthesizer(PureSoundNote.getInstance(), 16)),
    
    /**
     * VIOLIN - The representation of a violin
     */
    VIOLIN(new HarmonicNoteSynthesizer(
                new AdsrNoteSynthesizer(
                    new VibratoNoteSynthesizer(
                        PureSoundNote.getInstance(), 0.01, 5)
                    , 0.1,0.2,0.7,0.3)
                , 10)
            ),
            
    
    /**
     * GUITAR - The representation of a guitar
     */
    GUITAR(new ComplexHarmonicNoteSynthesizer(
                new AdsrNoteSynthesizer(
                        new VibratoNoteSynthesizer(
                                PureSoundNote.getInstance(),0.02,3)
                        , 0.008, 0.05, 0.2, 2.5)
                , 8, i -> i, (i, t) -> (1.5 / i))
            ),
    
    /**
     * PIANO - The representation of a piano
     */
    PIANO(new ComplexHarmonicNoteSynthesizer(
                new AdsrNoteSynthesizer(
                        PureSoundNote.getInstance()
                , 0.01, 0.3, 0.2, 0.5)
            , 10, i -> i, (i, t) -> (Math.exp(-2*i*t)/i))
          ),
    
    /**
     * FLUTE - The representation of a flute
     */
    FLUTE(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                    new VibratoNoteSynthesizer(
                            new SoundNoteSynthesizer(
                                    PureSoundNote.getInstance(),0.003)
                            , 0.01,5)
                    , 0.09, 0.1, 1, 0.3)
            , 5, i -> (2*i-1), (i, t) -> (1/(Math.pow(3, i-1))))
          ),
    
    
    /**
     * CLARINET - The representation of a clarinet
     */
    CLARINET(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    PureSoundNote.getInstance(), 0.015, 4),
                0.02, 0.1, 0.7, 0.2),
            7, i -> (2 * i - 1), (i, t) -> 1.0 / i)
        ),

    /**
     * HARPSICHORD - The representation of a harpsichord
     */
    HARPSICHORD(new HarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                PureSoundNote.getInstance(),
                0.005, 0.05, 0.3, 0.1),
            12)
        ),

    /**
     * ORGAN - The representation of a organ
     */
    ORGAN(new ComplexHarmonicNoteSynthesizer(
            new VibratoNoteSynthesizer(
                PureSoundNote.getInstance(), 0.005, 6),
            15, i -> i, (i, t) -> 1.0 / (i * i))
        ),

    /**
     * SAXOPHONE - The representation of a saxophone
     */
    SAXOPHONE(new AdsrNoteSynthesizer(
            new VibratoNoteSynthesizer(
                new SoundNoteSynthesizer(
                    PureSoundNote.getInstance(), 0.005),
                0.02, 5),
            0.02, 0.15, 0.6, 0.3)
        ),


    /**
     * CELLO - The representation of a cello
     */
    CELLO(new HarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    PureSoundNote.getInstance(), 0.012, 4),
                0.1, 0.15, 0.6, 0.4),
            6)
        ),

    /**
     * MARIMBA - The representation of a marimba
     */
    MARIMBA(new HarmonicNoteSynthesizer( //oui
            new AdsrNoteSynthesizer(
                PureSoundNote.getInstance(),
                0.003, 0.02, 0.15, 0.05),
           1)
        ),
    
    /**
     * BASS_CLARINET - The representation of a bass clarinet
     */
    BASS_CLARINET(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    PureSoundNote.getInstance(), 0.008, 3),
                0.12, 0.25, 0.6, 0.4),
            12,
            i -> (2*i - 1),           
            (i, t) -> 1.0 / (i * (1 + t))  
        )),

    /**
     * FRENCH_HORN - The representation of a french horn
     */
    FRENCH_HORN(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    TriangularSoundNote.getInstance(), 0.012, 4),
                0.15, 0.2, 0.7, 0.5),
            6,
            i -> i,                       
            (i, t) -> Math.exp(-i * t)    
        )),

    /**
     * HARP - The representation of a harp
     */
    HARP(new ComplexHarmonicNoteSynthesizer( //oui
            new AdsrNoteSynthesizer(
                PureSoundNote.getInstance(),
                0.01, 0.05, 0.4, 0.3),
            12,
            i -> i,                      
            (i, t) -> 1.0 / (i*i)        
        )),
    
    /**
     * ENGLISH_HORN - The representation of a english horn
     */
    ENGLISH_HORN(new HarmonicNoteSynthesizer( //oui
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    PureSoundNote.getInstance(), 0.009, 4),
                0.12, 0.18, 0.65, 0.35),
            13)
        ),
    
    
    /**
     * TRUMPET - The representation of a trumpet
     */
    TRUMPET(new AdsrNoteSynthesizer(new VibratoNoteSynthesizer(SawToothSoundNote.getInstance(), 0.008, 3), 0.02, 0.05, 0.5, 0.3), 0.4),
    
    /**
     * OBOE - The representation of a oboe
     */
    OBOE(new HarmonicNoteSynthesizer( //oui
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    SquareSoundNote.getInstance(), 0.01, 4),
                0.1, 0.15, 0.65, 0.3),
            12)
        ),
    
    /**
     * PHONE - The representation of a phone ringtone
     */
    PHONE(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                        PureSoundNote.getInstance(), 0, 0),
                0, 0, 0, 0),
            11, i -> i * 3, (i, t) -> 1.0 / (i + 1))
        ),
    
    /**
     * HANDPAN - The representation of a handpan
     */
    HANDPAN(new ComplexHarmonicNoteSynthesizer(
            new AdsrNoteSynthesizer(
                new VibratoNoteSynthesizer(
                    TriangularSoundNote.getInstance(), 0.1, 15),
                0.005, 0.02, 0.8, 0.05),
            5, i -> 2*i, (i, t) -> Math.pow(0.5, i*t))
        ),
    
    /**
     * NOKIA_RING - The representation of a nokia 3310 ringtone
     */
    NOKIA_RING(new AdsrNoteSynthesizer(
            new VibratoNoteSynthesizer(
                PureSoundNote.getInstance(), 0.02, 15),
            0.0005, 0.02, 0.1, 0.01)
        ),

    /**
     * TRIANGLE - The representation of a triangle
     */
    TRIANGLE(TriangleNoteSynthesizer.getInstance()
        ),
            
    /**
     * CYMBAL - The representation of a cymbal sound
     */
    CYMBAL(CymbalNoteSynthesizer.getInstance()),

    /**
     * BASS_DRUM - The representation of a bass drum
     */
    BASS_DRUM(BassDrumNoteSynthesizer.getInstance(),
            1),
    
    /**
     * BASS_DRUM - The representation of a bass drum
     */
    TIMPANI(TimpaniNoteSynthesizer.getInstance()),
    
    /**
     * SNARE - The representation of a snare
     */
    SNARE(SnareNoteSynthesizer.getInstance()),
    
    /**
     * XYLOPHONE - The representation of a xylophone
     */
    XYLOPHONE(XylophoneNoteSynthesizer.getInstance());
    
    /**
     * The synthesizer of the instrument
     */
    private final NoteSynthesizer synthesizer;
    
    /**
     *  The volume level for an instrument
     */
    private double volume;
    
    /**
     * Constructor for the instrument
     * @param synthesizer - the synthesizer of the instrument
     * @param volume : The volume level for an instrument
     */
    private Instruments(NoteSynthesizer synthesizer, double volume) {
        this.synthesizer = synthesizer;
        this.volume = volume;
    }
    
    /**
     * Constructor for the instrument
     * @param synthesizer - the synthesizer of the instrument
     */
    private Instruments(NoteSynthesizer synthesizer) {
        this(synthesizer,0.5);
    }
    
    /**
     * @return the synthesizer of the instrument
     */
    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }

    /**
     * Donne l'attribut volume de cette instance de Instruments.
     *
     * @return L'attribut volume de cette instance de Instruments.
     */
    public double getVolume() {
        return volume;
    }
}