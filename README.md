# LenSymphony - A simple music synthesizer library developed in Lens

This project provides a *Java* library for representing and synthesizing
musical pieces.
It allows users to define musical notes, silences, and staffs, and to
synthesize the sound of a complete musical piece using virtual instruments.

## Overview

This library is composed of the following classes:

```plantuml
hide empty members

' -------------------- '
' Note representations '
' -------------------- '

enum NoteValue {
    + {static} WHOLE
    + {static} HALF
    + {static} QUARTER
    + {static} EIGHTH
    + {static} SIXTEENTH
    + {static} THIRTY_SECOND
    + {static} SIXTY_FOURTH
    + {static} ONE_HUNDRED_TWENTY_EIGHTH
    + {static} TWO_HUNDRED_FIFTY_SIXTH
    - fractionOfWhole
    - type

    ~ NoteValue(fractionOfWhole: double, type: String)
    + duration(tempo: int): int
    + {static} fromString(type: String): NoteValue
}

enum PitchClass {
    + {static} C
    + {static} C_SHARP_D_FLAT
    + {static} D
    + {static} D_SHARP_E_FLAT
    + {static} E
    + {static} F
    + {static} F_SHARP_G_FLAT
    + {static} G
    + {static} G_SHARP_A_FLAT
    + {static} A
    + {static} A_SHARP_B_FLAT
    + {static} B

    + {static} fromName(name: String): PitchClass
}

class NotePitch {
    - {static} NB_OCTAVES: int
    - {static} NOTE_PITCHES: Map<PitchClass, NotePitch[]>
    - pitchClass: PitchClass
    - octave: int
    - frequency: double

    - NotePitch(pitchClass: PitchClass, octave: int, frequency: double)
    + {static} of(pitchClass: PitchClass, octave: int): NotePitch
    + {static} of(pitchClass: PitchClass, octave: int, alteration: int): NotePitch
    + alter(alteration: int): NotePitch
    + flat(): NotePitch
    + sharp(): NotePitch
    + frequency(): double
}

interface Note {
    + {abstract} getFrequency(): double
    + {abstract} getDuration(tempo: int): int
}

class Rest implements Note {
	- value: NoteValue
	+ Rest(value: NoteValue)
	+ getFrequency(): double
	+ getDuration(): int
}

class SimpleNote implements Note {
	- pitch: NotePitch
	- value: NoteValue
	+ SimpleNote(pitch: NotePitch, value: NoteValue)
	+ getFrequency(): double
	+ getDuration(tempo: int): int
}

class DottedNote implements Note {
	- note: Note
	+ DottedNote(note: Note)
	+ getFrequency(): double
	+ getDuration(tempo: int): int
}

class FermataNote implements Note {
	- note: Note
	+ FermataNote(note: Note)
	+ getFrequency(): double
	+ getDuration(tempo: int): int
}

SimpleNote --> NoteValue
SimpleNote --> NotePitch
Rest --> NoteValue
DottedNote --> Note
FermataNote --> Note

class TiedNote implements Note {
	- notes: List<Note>
	+ TiedNote()
	+ add(Note): void
	+ getFrequency(): double
	+ getDuration(): int
}

TiedNote --> Note

class ConcreteNoteFactory implements AbstractNoteFactory {
    - {static} instance: ConcreteNoteFactory

    - ConcreteNoteFactory()
    + {static} getInstance(): ConcreteNoteFactory
    + createRest(value: NoteValue): Note
    + createNote(pitch: NotePitch, value: NoteValue): Note
    + createDottedNote(note: Note): Note
    + createFermataOn(note: Note): Note
    + createTiedNotes(notes: Note[]): Note
    + createTiedNotes(notes: List<Note>): Note
}

interface AbstractNoteFactory {
    + {abstract} createRest(value: NoteValue): Note
    + {abstract} createNote(pitch: NotePitch, value: NoteValue): Note
    + {abstract} createDottedNote(note: Note): Note
    + {abstract} createFermataOn(note: Note): Note
    + {abstract} createTiedNotes(notes: Note[]): Note
    + {abstract} createTiedNotes(notes: List<Note>): Note
}

NotePitch o-- PitchClass
AbstractNoteFactory --> Note : << creates >>

enum Instruments {
    + {static} KAZOO
    + {static} TROMBONE
    + {static} VIOLIN
    + {static} GUITAR
    + {static} PIANO
    + {static} FLUTE
    + {static} CLARINET
    + {static} HARPSICHORD
    + {static} ORGAN
    + {static} SAXOPHONE
    + {static} CELLO
    + {static} MARIMBA
    + {static} BASS_CLARINET
    + {static} FRENCH_HORN
    + {static} HARP
    + {static} ENGLISH_HORN
    + {static} TRUMPET
    + {static} OBOE
    + {static} PHONE
    + {static} HANDPAN
    + {static} NOKIA_RING
    + {static} TRIANGLE
    + {static} CYMBAL
    + {static} BASS_DRUM
    + {static} TIMPANI

    - {final} synthesizer: NoteSynthesizer
    - volume: double

    - Instruments(synthesizer: NoteSynthesizer)
    + getSynthesizer(): NoteSynthesizer
    + getVolume(): double
}

Instruments --> NoteSynthesizer

class Staff implements Iterable {
    - listNotes: List<Note>
    - instrument: Instruments

    + Staff(listNotes: List<Note>, instrument: Instruments)
    + Staff(instrument: Instruments)
    + iterator(): Iterator<Note>
    + addNote(Note note): void
    + getInstrument(): Instruments
}

Staff --> Instruments
Staff --> Note

class MusicScore implements Iterable {
- staffList: List<Staff>
- tempo: int

+ MusicScore(staffList: List<Staff>, tempo: int)
+ getTempo(): int
+ iterator(): Iterator<Staff>
+ addStaff(Staff staff): void

}

MusicScore --> Staff

' ------- '
' Parsing '
' ------- '

class MusicXMLSaxParser {
    + MusicXMLSaxParser(noteFactory: AbstractNoteFactory)
    + getTempo(): int
    + getParts(): Map<String,List<Note>>
    + getNotes(partId: String): List<Note>
}

MusicXMLSaxParser --> AbstractNoteFactory : << uses >>

' --------------- '
' Sound synthesis '
' --------------- '

interface NoteSynthesizer {
    + {static} SAMPLE_RATE: int
    + {abstract} synthesize(note: Note, tempo: int, volume: double): double[]
}

class PureSoundNote implements NoteSynthesizer {
    - {static} instance: PureSoundNote

    - PureSoundNote()
    + {static} getInstance(): PureSoundNote
    + synthesize(Note note, int tempo, double volume): double[]
}

PureSoundNote --> Note

interface MusicSynthesizer {
    + {abstract} synthesize(): void
    + {abstract} getSamples(): double[]
    + {abstract} getAudioData(): byte[]
    + {abstract} play(): void
    + {abstract} save(filename: String): void
}

class SimpleMusicSynthesizer implements MusicSynthesizer {
    - volume: double
    - notes: Iterable<Note>
    - synthesizer: NoteSynthesizer
    - tempo: int
    - samples: double[]

    + SimpleMusicSynthesizer(tempo: int, notes: Iterable<Note>, synthetizer: NoteSynthesizer, volume: double)
    + synthesize(): void
    + getSamples(): double[]
}

class MultipleTrackSynthesizer implements MusicSynthesizer {
    - synthesizers : List<MusicSynthesizer>

    + MultipleTrackSynthesizer()
    + {static} createFromScore(score: MusicScore): void
    + add(MusicSynthesizer): void
    + synthesize(): void
    + getSamples(): double[]
    - getSamplesMaxSize(): void
}

MultipleTrackSynthesizer --> MusicSynthesizer

SimpleMusicSynthesizer o-- "*" Note
SimpleMusicSynthesizer o-- "1" NoteSynthesizer

abstract class NoteSynthesizerDecorator implements NoteSynthesizer {
    # synthesizer: NoteSynthesizer

    + NoteSynthesizerDecorator(NoteSynthesizer synthesizer)
    + synthesize(Note note, int tempo, double volume): double[]

}

NoteSynthesizerDecorator --> Note

class HarmonicNoteSynthesizer extends NoteSynthesizerDecorator {
    - harmonicNb: int

    + HarmonicNoteSynthesizer(NoteSynthesizer synthesizer, int harmonicNb)
    + synthesize(Note note, int tempo, double volume): double[]
}

class ComplexHarmonicNoteSynthesizer extends NoteSynthesizerDecorator {
    - harmonicNb: int
    - a: BiFunction<Integer, Double, Double>
    - h: IntUnaryOperator

    + ComplexHarmonicNoteSynthesizer(NoteSynthesizer synthesizer, int harmonicNb, h: IntUnaryOperator, a: BiFunction<Integer, Double, Double>)
    + synthesize(Note note, int tempo, double volume): double[]
}

class VibratoNoteSynthesizer extends NoteSynthesizerDecorator {
	- depth: double
    - speed: int
	
	+ VibratoNoteSynthesizer(NoteSynthesizer: synthesizer, depth: double, speed: int)
	+ synthesize(note: Note, tempo: int, volume: double): double[]
}

class SoundNoteSynthesizer extends NoteSynthesizerDecorator {
    - intensity: double
    - random: Random

    # SoundNoteSynthesizer(NoteSynthesizer synthesizer, double intensity)
    + synthesize(Note note, int tempo, double volume): double[]
}

class AdsrNoteSynthesizer extends NoteSynthesizerDecorator {
    - a: double
    - d: double
    - s: double
    - r: double

    + AdsrNoteSynthesizer(NoteSynthesizer synthesizer, double a, double d, double s, double r)
    + synthesize(Note note, int tempo, double volume): double[]
}

class TriangleNoteSynthesizer implements NoteSynthesizer {
	- {static} INSTANCE: TriangleNoteSynthesizer
	- {static} N: int
	
	- TriangleNoteSynthesizer()
	+ {static} getInstance(): TriangleNoteSynthesizer
	+ synthesize(note: Note, tempo: int, volume: double): double[]
}

class BassDrumNoteSynthesizer implements NoteSynthesizer {
	- INSTANCE: BassDrumNoteSynthesizer
	- end: int
	- start: int
	- BassDrumNoteSynthesizer()
	+ getInstance(): BassDrumNoteSynthesizer
	+ synthesize(Note note, int tempo, double volume): double[]
}


class CymbalNoteSynthesizer implements NoteSynthesizer {
    + {static} A
    + {static} D
    - {static} INSTANCE : CymbalNoteSynthesizer

    + CymbalNoteSynthesizer()
    + getInstance() : CymbalNoteSynthesizer
    + synthesize(Note note, int tempo, double volume): double[]

class TimpaniNoteSynthesizer implements NoteSynthesizer {
	- INSTANCE: TimpaniNoteSynthesizer
	
	- TimpaniNoteSynthesizer()
	+ getInstance(): TimpaniNoteSynthesizer
	+ synthesize(Note note, int tempo, double volume): double[]

}

class SnareNoteSynthesizer implements NoteSynthesizer {
	- INSTANCE: SnareNoteSynthesizer
	
	+ SnareNoteSynthesizer(a: double)
	+ getInstance(): SnareNoteSynthesizer
	+ synthesize(Note note, int tempo, double volume): double[]

}

class XylophoneNoteSynthesizer implements NoteSynthesizer {
	- INSTANCE: XylophoneNoteSynthesizer
    - {static} N: int
	
	+ XylophoneNoteSynthesizer()
	+ getInstance(): XylophoneNoteSynthesizer
	+ synthesize(Note note, int tempo, double volume): double[]

}

class TriangularSoundNote implements NoteSynthesizer {
    - INSTANCE : TriangularSoundNote
    
    - TriangularSoundNote()
    + {static} getInstance(): TriangularSoundNote
    + synthesize(Note note, int tempo, double volume): double[]
}

class SquareSoundNote implements NoteSynthesizer {
    - INSTANCE : SquareSoundNote
    
    - SquareSoundNote()
    + {static} getInstance(): SquareSoundNote
    + synthesize(Note note, int tempo, double volume): double[]
}

class SawToothSoundNote implements NoteSynthesizer {
    - INSTANCE : SawToothSoundNote
    
    - SawToothSoundNote()
    + {static} getInstance(): SawToothSoundNote
    + synthesize(Note note, int tempo, double volume): double[]
}

class TransposedNoteFactory implements AbstractNoteFactory {
    - transposition: int

    + TransposedNoteFactory(int transposition)
    - transpose(NotePitch originalPitch): NotePitch
    + createRest(NoteValue value): Note
    + createNote(NotePitch pitch, NoteValue value): Note
    + createDottedNote(Note note): Note
    + createFermataOn(Note note): Note
    + createTiedNotes(List<Note> notes): Note
}

TransposedNoteFactory --> NotePitch
TransposedNoteFactory --> Note

' ------------ '
' Main classes '
' ------------ '

class Example {
    - {static} noteFactory: AbstractNoteFactory
    - {static} noteSynthesizer: NoteSynthesizer
    + {static} main(args: String[]): void
}

class LenSymphony {
    - {static} noteFactory: AbstractNoteFactory
    - {static} noteSynthesizer: NoteSynthesizer
    - {static} createOptions(): Options
    + {static} main(args: String[]): void
}

Example --> AbstractNoteFactory : << uses >>
Example --> MusicXMLSaxParser : << uses >>
Example --> NoteSynthesizer : << uses >>
LenSymphony --> AbstractNoteFactory : << uses >>
LenSymphony --> MusicXMLSaxParser : << uses >>
LenSymphony --> NoteSynthesizer : << uses >>
```

## Feature list

| Features                                               | Design Pattern(s) (?)       | Author(s) |
|--------------------------------------------------------|-----------------------------|-----------|
| Representation of a note's pitch (name + octave)       |                             |           |
| Representation of a note/silence value                 |                             |           |
| Representation of a musical note                       |                             | Timothee  |
| Representation of a silence                            |                             | Simon     |
| Representation of a point on a note                    | Decorator                   | Timothee  |
| Representation of a fermata                            | Decorator                   | Timothee  |
| Representation of a tie between notes                  | Composite                   | Simon     |
| Representation of a staff                              | Iterable                    | Evan      |
| Traversal of notes/silences in a staff                 |                             |           |
| Synthesis of a multiple staff score                    | Composite                   | Simon     |
| Representation of a musical piece                      | Iterable                    | Adam      |
| Creation of musical elements (notes, silences)         | AbstractFactory + Singleton | Adam      |
| Generation of the "pure" sound for a note              | Singleton                   | Evan      |
| Addition of harmonics to the sound of a note           | Decorator                   | Evan      |
| Application of an ADSR envelope to the sound of a note | Decorator                   | Adam      |
| Application of a vibrato to the sound of a note        | Decorator                   | Timothee  |
| Addition of random noise to the sound of a note        | Decorator                   | Evan      |
| Creating a new instrument                              |                             | Adam      |
| Synthesis of the bass drum sound                       | Strategy + Singleton        | Timothee  |
| Synthesis of the snare drum sound                      | Strategy + Singleton        | Evan      |
| Synthesis of the cymbal sound                          | Strategy + Singleton        | Adam      |
| Synthesis of the triangle sound                        | Strategy + Singleton        | Simon     |
| Synthesis of the timpani sound                         | Strategy + Singleton        | Simon     |
| Synthesis of the xylophone sound                       | Strategy + Singleton        | Evan      |
| Definition of virtual instruments                      |                             | All       |
| Synthesis of the ensemble piece sound                  |                             | Simon     |
| Command line management                                |                             | Simon     |

## Team

This project has been developed by:

- Evan Lenglart
- Adam Delettre
- Simon Cohet
- Timothee Gros
