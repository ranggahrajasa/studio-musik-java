package com.mycompany.Studio;

import java.util.List;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    public void saveReceiptToFile(List<MusicalInstrument> rack, List<String> instrumentCodes, String fileName) {
        List<ReceiptLog> receiptLogs = new ArrayList<>();
        for (int i = 0; i < rack.size(); i++){
            MusicalInstrument instrument = rack.get(i);
            int totalFee = instrument.rentalPrice * instrument.rentalDuration;
            
            receiptLogs.add(new ReceiptLog(instrumentCodes.get(i), instrument.instrumentName, instrument.rentalDuration, totalFee));
        }
        LocalDateTime localTimeData = LocalDateTime.now();
        DateTimeFormatter showTimeFormat = DateTimeFormatter.ofPattern("dd-MM-yy HH-mm-ss");
        String transactionTimeFormatted = localTimeData.format(showTimeFormat);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("============================================");
            writer.newLine();
            writer.write("       RANGGAH MUSIC STUDIO RECEIPT        ");
            writer.newLine();
            writer.write("============================================");
            writer.newLine();
            writer.write("Transaction Date : " + localTimeData.format(showTimeFormat));
            writer.newLine();
            writer.write("--------------------------------------------");
            writer.newLine();
            int index = 0;

            for (ReceiptLog log : receiptLogs) {
                String logTransaksi = String.format("[%s] %s - Duration: %d hr(s) - Fee: IDR %d",
                        log.code(),
                        log.name(),
                        log.duration(),
                        log.fee());

                writer.write(logTransaksi);
                writer.newLine();
                index++;
            }
            int totalRevenue = calculateTotalRental(rack);
            int totalElectricity = calculateTotalElectricityBill(rack);
            writer.write("--------------------------------------------");
            writer.newLine();

            writer.write("Total Revenue     : IDR " + totalRevenue);
            writer.newLine();
            writer.write("Electricity Cost  : IDR " + totalElectricity);
            writer.newLine();
            writer.write("============================================");
            writer.newLine();
            writer.newLine();
            writer.newLine();

            System.out.println("\n[SYSTEM SUCCESS] Transaction receipt successfully saved to '" + fileName + "'!");
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Failed to write receipt file: " + e.getMessage());
        }
    }
}
