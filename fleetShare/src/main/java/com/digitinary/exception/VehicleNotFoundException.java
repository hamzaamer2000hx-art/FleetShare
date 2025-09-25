package com.digitinary.exception;

/**
 * exception thrown when a requested {Vehicle} cannot be found
 * in the repository
 */
public class VehicleNotFoundException extends RuntimeException{

    /**
     * create a new exception with the given message.
     * @param message a descriptive error message
     */
    public VehicleNotFoundException(String message) {
        super(message);
    }

}
