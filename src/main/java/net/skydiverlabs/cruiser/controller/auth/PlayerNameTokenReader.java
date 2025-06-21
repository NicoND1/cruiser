package net.skydiverlabs.cruiser.controller.auth;

import io.micronaut.security.token.reader.HttpHeaderTokenReader;
import jakarta.inject.Singleton;

/**
 * @author Nico_ND1
 */
@Singleton
public class PlayerNameTokenReader extends HttpHeaderTokenReader {
    @Override
    protected String getPrefix() {
        return null;
    }

    @Override
    protected String getHeaderName() {
        return "PLAYER-NAME";
    }
}
