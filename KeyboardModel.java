package com.mycompany.Studio;

/**
 * Enumeration of keyboard model presets with specification attributes and
 * standard rental rates.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public enum KeyboardModel {

    YAMAHA_PSR("Yamaha PSR-SX900", 60000, 61),
    ROLAND_RD("Roland RD-2000", 90000, 88);

    /**
     * Official model name
     */
    private final String modelName;

    /**
     * Rental rate per hour (IDR)
     */
    private final int rentalPrice;

    /**
     * Total physical keys
     */
    private final int keyCount;

    /**
     * Private enum constructor for KeyboardModel.
     *
     * @param modelName Preset model name
     * @param rentalPrice Rental rate per hour
     * @param keyCount Total keys
     */
    private KeyboardModel(String modelName, int rentalPrice, int keyCount) {
        this.modelName = modelName;
        this.rentalPrice = rentalPrice;
        this.keyCount = keyCount;
    }

    /**
     * @return Keyboard model name
     */
    public String getModelName() {
        return modelName;
    }

    /**
     * @return Rental cost per hour
     */
    public int getRentalPrice() {
        return rentalPrice;
    }

    /**
     * @return Total physical keys
     */
    public int getKeyCount() {
        return keyCount;
    }
}
