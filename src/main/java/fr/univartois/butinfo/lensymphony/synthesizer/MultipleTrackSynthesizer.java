/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 simon.cohet
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.ArrayList;
import java.util.List;

import fr.univartois.butinfo.lensymphony.musicscore.MusicScore;
import fr.univartois.butinfo.lensymphony.staff.Staff;

/**
 * MultipleTrackSynthesizer is a group od multiples MusicSynthesizer that can be used as
 * one
 *
 * @author simon.cohet
 *
 * @version 0.1.0
 */
public class MultipleTrackSynthesizer implements MusicSynthesizer {

    /**
     * The synthesizers grouped in MultipleTrackSynthesizer
     */
    private List<MusicSynthesizer> synthesizers;

    /**
     * Create a new instance of MultipleTrackSynthesizer.
     */
    public MultipleTrackSynthesizer() {
        synthesizers = new ArrayList<>();
    }

    /**
     * Add a new syntesize to the list of current synthesizers
     * 
     * @param synthesizer the synthesizer to add
     */
    public void add(MusicSynthesizer synthesizer) {
        synthesizers.add(synthesizer);
    }

    /**
     * Create a new instance of MultipleTrackSynthesizer from a music score
     * 
     * @param score the score to create an instance of MultipleTrackSynthesizer from
     * 
     * @return the instance of MultipleTrackSynthesizer created
     */
    public static MultipleTrackSynthesizer createFromScore(MusicScore score) {
        MultipleTrackSynthesizer multipleSynthesizer = new MultipleTrackSynthesizer();
        for (Staff staff : score) {
            NoteSynthesizer noteSynthesizer = staff.getInstrument().getSynthesizer();
            MusicSynthesizer musicSynthetizer = new SimpleMusicSynthesizer(score.getTempo(),
                    staff, noteSynthesizer, staff.getInstrument().getVolume());
            multipleSynthesizer.add(musicSynthetizer);
        }
        return multipleSynthesizer;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer#synthesize()
     */
    @Override
    public void synthesize() {
        for (MusicSynthesizer musicSynthesizer : synthesizers) {
            musicSynthesizer.synthesize();
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer#getSamples()
     */
    @Override
    public double[] getSamples() {
        int samplesMaxSize = getSamplesMaxSize();
        double[] samples = new double[samplesMaxSize];
        for (MusicSynthesizer musicSynthesizer : synthesizers) {
            for (int i = 0; i < samplesMaxSize; i++) {
                if (i < musicSynthesizer.getSamples().length) {
                    samples[i] += musicSynthesizer.getSamples()[i];
                }
            }
        }
        for (int i = 0; i < samplesMaxSize; i++) {
            samples[i] /= synthesizers.size();
        }
        return samples;
    }

    /**
     * Search for the longest samples size from the synthesizers
     * 
     * @return the longest samples size
     */
    private int getSamplesMaxSize() {
        int samplesMaxSize = 0;
        for (MusicSynthesizer musicSynthesizer : synthesizers) {
            if (samplesMaxSize < musicSynthesizer.getSamples().length) {
                samplesMaxSize = musicSynthesizer.getSamples().length;
            }
        }
        return samplesMaxSize;
    }

}
