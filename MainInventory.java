package com.mycompany.Studio;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

/**
 * Main Entry Point class for studio rental tracking and transaction processing.
 * Includes interactive console interface, input validation, catalog lookup, and
 * expense reporting.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class MainInventory {

    /**
     * Helper method to safely parse integer input from console with data type
     * exception protection.
     *
     * @param input Active console Scanner
     * @param prompt Prompt message for user
     * @return Valid parsed integer input
     */
    public static int readValidInteger(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                int number = input.nextInt();
                input.nextLine();
                return number;
            } catch (Exception e) {
                System.out.println("[ERROR] Input must be a valid integer! Please try again.");
                input.nextLine();
            }
        }
    }

    public static int readValidRentalDuration(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                int duration = input.nextInt();
                input.nextLine();

                if (duration <= 0) {
                    throw new InvalidRentalDurationException("[BUSINESS ERROR] Duration must be atleast 1 hour!");
                }
                if (duration > 12) {
                    throw new InvalidRentalDurationException("[BUSINESS ERROR] Maximun rental duration is 12 hours per transaction!");
                }
                return duration;

            } catch (InvalidRentalDurationException e) {
                System.out.println(e.getMessage()
                );
            } catch (Exception e) {
                System.out.println("[ERROR] Input must be a valid integer! Please try again.");
                input.nextLine();
            }
        }

    }

    /**
     * Application main execution flow.
     *
     * @param args Command line arguments (unused)
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== MUSIC STUDIO RENTAL SYSTEM ===");
        System.out.println("Enter instrument data: ");

        StudioManager manager = new StudioManager();

        List<MusicalInstrument> studioRack = new ArrayList<>();
        Map<String, MusicalInstrument> studioCatalog = new HashMap<>();
        List<String> instrumentCodes = new ArrayList<>();
        int instrumentIndex = 1;
        int guitarIndex = 1;
        int keyboardIndex = 1;

        boolean error = true;
        while (error) {
            System.out.println("--- Instrument Data #" + instrumentIndex + " ---");
            System.out.println("Select instrument type: ");
            System.out.println("1 = Guitar");
            System.out.println("2 = Keyboard");
            String typeChoice = input.nextLine();
            InstrumentCategory category = null;

            if (typeChoice.equalsIgnoreCase("1")) {
                category = InstrumentCategory.GUITAR;
            } else if (typeChoice.equalsIgnoreCase("2")) {
                category = InstrumentCategory.KEYBOARD;
            } else {
                System.out.println("Invalid selection!");
                System.out.println("Please re-enter the data!");
                System.out.println("-------------------------------");
                error = true;
                continue;
            }

            error = false;

            if (category == InstrumentCategory.GUITAR) {
                boolean invalidChoice = true;
                while (invalidChoice) {
                    System.out.println("Select guitar model: ");
                    System.out.println("1. Fender Stratocaster (IDR 50,000/hr | 6 Strings)");
                    System.out.println("2. Gibson Les Paul (IDR 75,000/hr | 6 Strings)");
                    System.out.println("3. Ibanez Superstrat (IDR 70,000/hr | 6 Strings)");
                    String selection = input.nextLine();
                    GuitarModel guitarModel;
                    if (selection.equalsIgnoreCase("1")) {
                        guitarModel = GuitarModel.STRATOCASTER;
                    } else if (selection.equalsIgnoreCase("2")) {
                        guitarModel = GuitarModel.LES_PAUL;
                    } else if (selection.equalsIgnoreCase("3")) {
                        guitarModel = GuitarModel.SUPERSTRAT;
                    } else {
                        System.out.println("Invalid selection!");
                        System.out.println("Please re-enter the data!");
                        System.out.println("-------------------------------");
                        invalidChoice = true;
                        continue;
                    }
                    int rentalPrice = guitarModel.getRentalPrice();
                    int stringCount = guitarModel.getStringCount();
                    int rentalDuration = readValidRentalDuration(input, "Enter rental duration (hours): ");
                    instrumentCodes.add(String.format("GTR-%02d", guitarIndex));
                    studioRack.add(new Guitar(guitarModel.getModelName(), rentalPrice, stringCount, rentalDuration));
                    studioCatalog.put(instrumentCodes.get(instrumentIndex - 1), studioRack.get(instrumentIndex - 1));
                    instrumentIndex++;
                    guitarIndex++;
                    invalidChoice = false;
                }

            } else if (category == InstrumentCategory.KEYBOARD) {
                boolean invalidChoice = true;
                while (invalidChoice) {
                    System.out.println("Select keyboard model: ");
                    System.out.println("1. Yamaha PSR-SX900 (IDR 60,000/hr | 61 Keys)");
                    System.out.println("2. Roland RD-2000 (IDR 90,000/hr | 88 Keys)");
                    String selection = input.nextLine();
                    KeyboardModel keyboardModel;
                    if (selection.equalsIgnoreCase("1")) {
                        keyboardModel = KeyboardModel.YAMAHA_PSR;
                    } else if (selection.equalsIgnoreCase("2")) {
                        keyboardModel = KeyboardModel.ROLAND_RD;
                    } else {
                        System.out.println("Invalid selection!");
                        System.out.println("Please re-enter the data!");
                        System.out.println("-------------------------------");
                        invalidChoice = true;
                        continue;

                    }
                    int rentalPrice = keyboardModel.getRentalPrice();
                    int keyCount = keyboardModel.getKeyCount();
                    int rentalDuration = readValidRentalDuration(input, "Enter rental duration (hours): ");
                    instrumentCodes.add(String.format("KBD-%02d", keyboardIndex));
                    studioRack.add(new Keyboard(keyboardModel.getModelName(), rentalPrice, keyCount, rentalDuration));
                    studioCatalog.put(instrumentCodes.get(instrumentIndex - 1), studioRack.get(instrumentIndex - 1));
                    instrumentIndex++;
                    keyboardIndex++;
                    invalidChoice = false;
                }
            }

            System.out.println("Would you like to add more entries?");
            System.out.println("A = Yes");
            System.out.println("Any other key = No");
            String addMore = input.nextLine();
            if (addMore.equalsIgnoreCase("A")) {
                error = true;
            }

        }

        System.out.println("----------------------------------------");

        List<Powerable> outletList = new ArrayList<>();

        instrumentIndex = 0;
        for (MusicalInstrument instrument : studioRack) {
            instrument.displayInfo();
            if (instrument instanceof Powerable) {
                Powerable powerableDevice = (Powerable) instrument;
                outletList.add(powerableDevice);
                powerableDevice.plugIn();
                System.out.println("Power consumption: " + powerableDevice.getWattage() + " Watts.");
            }
            if (instrument instanceof Guitar) {
                Guitar currentGuitar = (Guitar) instrument;
                currentGuitar.strum();
            } else if (instrument instanceof Keyboard) {
                Keyboard currentKeyboard = (Keyboard) instrument;
                currentKeyboard.chime();
            }
            System.out.println("Instrument Code: " + instrumentCodes.get(instrumentIndex));
            System.out.println("----------------------------------------");
            instrumentIndex++;
        }

        manager.checkAllPowerConnections(outletList);

        int totalRevenue = manager.calculateTotalRental(studioRack);
        System.out.println("Total studio revenue: IDR " + totalRevenue + " | Note: Includes maintenance fees.");
        int totalElectricity = manager.calculateTotalElectricityBill(studioRack);
        System.out.println("Total studio electricity cost: IDR " + totalElectricity + ".");

        System.out.println("----------------------------------------");

        System.out.println("=== CATALOG SEARCH FEATURE ===");
        System.out.println("Enter instrument code to search: ");
        String searchCode = input.nextLine();

        MusicalInstrument searchResult = studioCatalog.get(searchCode);

        if (searchResult != null) {
            System.out.println("Instrument found!");
            searchResult.displayInfo();
        } else {
            System.out.println("Instrument code not found.");
        }

        manager.printAcousticInstruments(studioRack);

        manager.saveReceiptToFile(studioRack, instrumentCodes, "studio_receipt.txt");
    }
}
