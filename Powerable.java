package com.mycompany.Studio;

/**
 * Interface contract for musical instrument devices that require electrical
 * power. Provides standard operational methods for power usage and electricity
 * tariffs.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public interface Powerable {

    /**
     * Connects the device to the studio power outlet.
     */
    void plugIn();

    /**
     * Retrieves the estimated power consumption of the device.
     *
     * @return Power consumption in Watts
     */
    int getWattage();

    /**
     * Retrieves the electricity rate per Watt.
     *
     * @return Electricity rate per Watt
     */
    int getRatePerWatt();

    /**
     * Standard constant rate for studio electricity per Watt.
     */
    int RATE_PER_WATT = 500;
}
