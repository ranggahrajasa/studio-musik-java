package com.mycompany.Studio;

/**
 * Class representing a Guitar instrument, subclass of
 * {@link MusicalInstrument}.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class Guitar extends MusicalInstrument {

    /**
     * Number of guitar strings
     */
    private final int stringCount;

    /**
     * Constructor to create a new Guitar object.
     *
     * @param instrumentName Guitar model name
     * @param rentalPrice Rental price per hour (IDR)
     * @param stringCount Number of strings
     * @param rentalDuration Rental duration (hours)
     */
    public Guitar(String instrumentName, int rentalPrice, int stringCount, int rentalDuration) {
        super(instrumentName, rentalPrice, rentalDuration);
        this.stringCount = stringCount;
    }

    /**
     * Retrieves the number of guitar strings.
     *
     * @return String count
     */
    public int getStringCount() {
        return stringCount;
    }

    /**
     * Simulates guitar strumming sound.
     */
    public void strum() {
        System.out.println("Instrument named " + instrumentName + " plays STRUMMM and features " + stringCount + " strings.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Additional note: This instrument is played by plucking/strumming.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void play() {
        System.out.println("Plucking guitar strings...");
    }
}
