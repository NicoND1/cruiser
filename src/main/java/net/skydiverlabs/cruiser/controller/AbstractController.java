package net.skydiverlabs.cruiser.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.security.annotation.Secured;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

/**
 * @author Nico_ND1
 */
@Secured("ROLE_API")
public abstract class AbstractController {
    protected <DEO, DTO extends DEO> @NotNull HttpResponse<DTO> response(
        @NotNull DEO dataEntityObject,
        @NotNull Function<DEO, DTO> dtoConverter,
        @NotNull Function<DTO, HttpResponse<DTO>> responseFunction
    ) {
        DTO dto = dtoConverter.apply(dataEntityObject);
        return responseFunction.apply(dto);
    }
}
