package net.skydiverlabs.cruiser.controller;

import io.micronaut.core.annotation.AnnotationValue;
import io.micronaut.core.convert.ArgumentConversionContext;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.bind.binders.AnnotatedRequestArgumentBinder;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Singleton
public class ResolveBinder implements AnnotatedRequestArgumentBinder<Resolved, Object> {
    private final List<FindService<?>> findServices;

    @Inject
    public ResolveBinder(List<FindService<?>> findServices) {
        this.findServices = findServices;
    }

    @Override
    public Class<Resolved> getAnnotationType() {
        return Resolved.class;
    }

    @Override
    public BindingResult<Object> bind(ArgumentConversionContext<Object> context, HttpRequest<?> source) {
        AnnotationValue<Resolved> resolved = context.getAnnotation(Resolved.class);
        Class<?> type = resolved.classValue("value").orElseThrow();
        for (FindService<?> findService : this.findServices) {
            if (findService.getClass().isAssignableFrom(type)) {
                String value = source.getHeaders().get(findService.getHeaderKey());
                Optional<?> optionalObject = findService.find(value);

                if (optionalObject.isPresent()) {
                    Object object = optionalObject.get();
                    return () -> Optional.of(object);
                }
            }
        }

        return BindingResult.unsatisfied();
    }
}
