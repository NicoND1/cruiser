package net.skydiverlabs.cruiser.controller;

import io.micronaut.security.token.reader.HttpHeaderTokenReader;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class ApiKeyTokenReader extends HttpHeaderTokenReader {
    @Override
    protected String getPrefix() {
        log.info("getPrefix");
        return null;
    }

    @Override
    protected String getHeaderName() {
        log.info("getHeaderName");
        return "X-API-KEY";
    }
}
