package net.skydiverlabs.cruiser.mirror.domain;

import io.micronaut.core.convert.ArgumentConversionContext;
import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.bind.binders.AnnotatedRequestArgumentBinder;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class MirrorConnectionBinder implements AnnotatedRequestArgumentBinder<Network, MirrorConnection> {
    @Override
    public Class<Network> getAnnotationType() {
        return Network.class;
    }

    @Override
    public BindingResult<MirrorConnection> bind(ArgumentConversionContext<MirrorConnection> context, HttpRequest<?> source) {
        HttpHeaders headers = source.getHeaders();
        if (headers.contains("Mirror-Host") && headers.contains("Mirror-Port")) {
            String host = headers.get("Mirror-Host");
            String port = headers.get("Mirror-Port");

            log.info("Mirror-Host: " + host);
            return () -> Optional.of(new MirrorConnectionDto(host, Integer.parseInt(port)));
        }
        log.info("Mirror-Host or Mirror-Port not found in headers: " + headers.asMap());
        return BindingResult.empty();
    }
}
