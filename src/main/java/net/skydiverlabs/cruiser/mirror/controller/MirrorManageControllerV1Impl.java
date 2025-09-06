package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import net.skydiverlabs.beater.mirror.controller.MirrorManageControllerV1;
import net.skydiverlabs.beater.mirror.domain.Mirror;
import net.skydiverlabs.beater.mirror.domain.MirrorDto;
import net.skydiverlabs.beater.mirror.domain.MirrorListRequestResult;
import net.skydiverlabs.cruiser.mirror.service.MirrorFindService;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
@Controller("/mirror/servers")
@Secured("ROLE_API")
public class MirrorManageControllerV1Impl implements MirrorManageControllerV1 {
    private final MirrorFindService mirrorFindService;

    @Inject
    public MirrorManageControllerV1Impl(MirrorFindService mirrorFindService) {
        this.mirrorFindService = mirrorFindService;
    }

    @Override
    public MirrorListRequestResult findAllMirrors(boolean includeInactive) {
        Collection<Mirror> mirrors;
        if (includeInactive) {
            mirrors = this.mirrorFindService.findAllMirrors();
        } else {
            mirrors = this.mirrorFindService.findAllActiveMirrors();
        }

        return new MirrorListRequestResult(mirrors.stream()
            .map(MirrorDto::of)
            .toList());
    }
}
