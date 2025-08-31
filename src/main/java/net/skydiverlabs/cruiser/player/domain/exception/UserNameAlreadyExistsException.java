package net.skydiverlabs.cruiser.player.domain.exception;

import io.micronaut.http.HttpStatus;
import net.skydiverlabs.beater.domain.request.exception.RequestException;

/**
 * @author Nico_ND1
 */
public class UserNameAlreadyExistsException extends RequestException {
    public UserNameAlreadyExistsException() {
        super(HttpStatus.CONFLICT);
    }
}
