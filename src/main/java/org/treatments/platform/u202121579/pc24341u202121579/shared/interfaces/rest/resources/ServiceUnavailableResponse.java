package org.treatments.platform.u202121579.pc24341u202121579.shared.interfaces.rest.resources;

/**
 * Service Unavailable Response DTO.
 *
 * @param status  the HTTP status code associated with the error
 * @param error   the short description or reason phrase for the error
 * @param message the human-readable error message providing additional details
 *
 */
public record ServiceUnavailableResponse(
        int status, String error, String message
) {
}

