package com.digitinary.exception;

import com.digitinary.domain.trip.TripState;

/**
 * Exception thrown when an operation is attempted on a { Trip}
 *  that is not in a valid state for that operation.
 */
public class InvalidTripStateException extends RuntimeException{
    /**
     * Create a new exception with the given message.
     *
     * @param message a descriptive error message
     */

    public InvalidTripStateException(String message) {
        super(message);
    }

}
