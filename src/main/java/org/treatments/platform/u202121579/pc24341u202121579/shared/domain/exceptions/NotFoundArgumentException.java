package org.treatments.platform.u202121579.pc24341u202121579.shared.domain.exceptions;

/**
 * Exception thrown when a required argument is not found
 */
public class NotFoundArgumentException extends RuntimeException {

    /**
     * Constructor for NotFoundArgumentException
     *
     * @param message The exception message
     */
    public NotFoundArgumentException(String message) {
        super(message);
    }

}
