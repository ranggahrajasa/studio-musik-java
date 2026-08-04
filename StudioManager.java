package com.mycompany.Studio;

import java.util.List;

/**
 * Operational manager and financial calculator for Music Studio operations.
 * Utilizes Java Stream API for functional and efficient data processing.
 * 
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class StudioManager {

    /**
     * Calculates total accumulated rental fees for all registered instruments,
     * including maintenance/extra fees per specification.
     * 
     * @param rack List of rented musical instruments
     * @return Total overall rental cost (IDR)
     */
    public int calculateTotalRental(List<MusicalInstrument> rack) {
        return rack.stream()
                .mapToInt(instrument -> {
                    int total = instrument.rentalPrice * instrument.rentalDuration;
                    if (instrument instanceof Guitar) {
                        int extra = 5000 * ((Guitar) instrument).getStringCount();
                        total = total + extra;
                    } else if (instrument instanceof Keyboard) {
                        total = total + 10000;
                    }
                    return total;
                })
                .sum();
    }

    /**
     * Calculates total electricity utility bill for powered instruments.
     * 
     * @param rack List of musical instruments
     * @return Estimated total electricity bill (IDR)
     */
    public int calculateTotalElectricityBill(List<MusicalInstrument> rack) {
        return rack.stream()
                .filter(instrument -> instrument instanceof Powerable)
                .mapToInt(instrument -> {
                    Powerable powerableDevice = (Powerable) instrument;
                    return powerableDevice.getWattage() * powerableDevice.getRatePerWatt() * instrument.rentalDuration;
                })
                .sum();
    }

    /**
     * Verifies grid connection for all power-dependent devices.
     * 
     * @param outletList List of powered devices
     */
    public void checkAllPowerConnections(List<Powerable> outletList) {
        for (Powerable device : outletList) {
            device.plugIn();
        }
    }

    /**
     * Filters and prints all acoustic / non-powered instruments.
     * 
     * @param rack List of musical instruments
     */
    public void printAcousticInstruments(List<MusicalInstrument> rack) {
        rack.stream()
                .filter(instrument -> !(instrument instanceof Powerable))
                .forEach(instrument -> System.out.println("Acoustic Instrument: " + instrument.instrumentName));
    }
}