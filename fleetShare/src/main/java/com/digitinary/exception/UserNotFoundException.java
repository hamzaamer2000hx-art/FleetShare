package com.digitinary.exception;

/**
 * an exception is thrown when a requested {User} is not found
 * in the repository
 */
public class UserNotFoundException extends RuntimeException{
    /**
     * create a new exception with the given message
     * @param message a descriptive error message
     */
    public UserNotFoundException(String message) {
        super(message);
    }

}
