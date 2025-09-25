package com.digitinary.exception;

/**
 * an exception thrown when a requested {Vehicle} is found but not available
 * for starting a new trip
 */
public class VehicleNotAvailableException  extends RuntimeException{
    /**
     * creates a new exception with the given message
     * @param message a descriptive error message
     */
    public VehicleNotAvailableException(String message) {
        super(message);
    }

}
