package com.mycompany.Studio;

/**
 * Abstract base class serving as the blueprint for all musical instruments in
 * Ranggah Studio.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public abstract class MusicalInstrument {

    /**
     * Model name of the musical instrument
     */
    protected String instrumentName;

    /**
     * Rental price per hour in IDR
     */
    protected int rentalPrice;

    /**
     * Rental duration in hours
     */
    protected int rentalDuration;

    /**
     * Main constructor to initialize basic instrument attributes.
     *
     * @param instrumentName Model name of the instrument
     * @param rentalPrice Rental price per hour (IDR)
     * @param rentalDuration Rental duration (hours)
     */
    public MusicalInstrument(String instrumentName, int rentalPrice, int rentalDuration) {
        this.instrumentName = instrumentName;
        this.rentalPrice = rentalPrice;
        this.rentalDuration = rentalDuration;
    }

    /**
     * Displays basic specifications and rental cost of the instrument.
     */
    public void displayInfo() {
        System.out.println("Instrument: " + instrumentName + " | Rental Fee: IDR " + rentalPrice + "/hour");
    }

    /**
     * Abstract method defining the action when the instrument is played.
     */
    public abstract void play();

    /**
     * Prints the standard header for the studio application.
     */
    public final void printStudioHeader() {
        System.out.println("=== RANGGAH MUSIC STUDIO APPLICATION ===");
    }
}
