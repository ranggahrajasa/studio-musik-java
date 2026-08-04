package com.mycompany.Studio;

/**
 * Enumeration of guitar model presets with specification attributes and standard rental rates.
 * 
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public enum GuitarModel {

    STRATOCASTER("Fender Stratocaster", 50000, 6),
    LES_PAUL("Gibson Les Paul", 75000, 6),
    SUPERSTRAT("Ibanez Superstrat", 70000, 6);

    /** Official model name */
    private final String modelName;

    /** Rental rate per hour (IDR) */
    private final int rentalPrice;

    /** Number of strings */
    private final int stringCount;

    /**
     * Private enum constructor for GuitarModel.
     * 
     * @param modelName   Preset model name
     * @param rentalPrice Rental rate per hour
     * @param stringCount String count
     */
    private GuitarModel(String modelName, int rentalPrice, int stringCount) {
        this.modelName = modelName;
        this.rentalPrice = rentalPrice;
        this.stringCount = stringCount;
    }

    /**
     * @return Guitar model name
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
     * @return Guitar string count
     */
    public int getStringCount() {
        return stringCount;
    }
}