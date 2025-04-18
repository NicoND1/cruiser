package net.skydiverlabs.cruiser.mirror.domain;

import io.micronaut.core.convert.ArgumentConversionContext;
import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.bind.binders.AnnotatedRequestArgumentBinder;
import jakarta.inject.Singleton;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Singleton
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

            return () -> Optional.of(new MirrorConnectionDto(null, host, Integer.parseInt(port)));
        }
        return BindingResult.empty();
    }
}
