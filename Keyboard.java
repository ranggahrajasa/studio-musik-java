package com.mycompany.Studio;

/**
 * Class representing a Keyboard instrument, subclass of
 * {@link MusicalInstrument} and implementing the {@link Powerable} interface.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class Keyboard extends MusicalInstrument implements Powerable {

    /**
     * Number of physical keys on the keyboard
     */
    private final int keyCount;

    /**
     * Constructor to create a new Keyboard object.
     *
     * @param instrumentName Keyboard model name
     * @param rentalPrice Rental price per hour (IDR)
     * @param keyCount Total physical keys
     * @param rentalDuration Rental duration (hours)
     */
    public Keyboard(String instrumentName, int rentalPrice, int keyCount, int rentalDuration) {
        super(instrumentName, rentalPrice, rentalDuration);
        this.keyCount = keyCount;
    }

    /**
     * Simulates the sound of a keyboard instrument.
     */
    public void chime() {
        System.out.println("Instrument named " + instrumentName + " plays TINGGG and features " + keyCount + " keys.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Additional note: This is a key-triggered instrument.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void play() {
        System.out.print("Pressing keyboard keys...");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void plugIn() {
        System.out.println(instrumentName + " successfully plugged into the studio outlet.");
    }

    /**
     * {@inheritDoc}
     *
     * @return Fixed power consumption of 45 Watts
     */
    @Override
    public int getWattage() {
        return 45;
    }

    /**
     * {@inheritDoc}
     *
     * @return Fixed rate based on {@link Powerable#RATE_PER_WATT}
     */
    @Override
    public int getRatePerWatt() {
        return RATE_PER_WATT;
    }
}
