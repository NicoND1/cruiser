package net.skydiverlabs.cruiser.controller;

import io.micronaut.context.annotation.Value;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

/**
 * @author Nico_ND1
 */
@Controller("/status")
public class StatusController {
    @Value("${app.version}")
    private String version;
    @Get
    public HttpResponse<String> getVersion() {
        return HttpResponse.ok(version);
    }
}
