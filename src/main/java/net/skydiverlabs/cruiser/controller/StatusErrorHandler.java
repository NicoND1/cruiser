package net.skydiverlabs.cruiser.controller;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;

/**
 * @author Nico_ND1
 */
@Singleton
public class StatusErrorHandler {
    @Error(exception = EntityNotFoundException.class)
    public HttpResponse<Object> notFoundException(HttpRequest<?> request) {
        return HttpResponse.status(HttpStatus.NOT_FOUND).body("Entity not found");
    }
}
