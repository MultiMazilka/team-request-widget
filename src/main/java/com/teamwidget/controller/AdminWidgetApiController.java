package com.teamwidget.controller;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.AdminWidgetRegistrationRequest;
import com.teamwidget.web.AdminWidgetRegistrationResponse;
import jakarta.validation.Valid;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/admin/widgets")
public class AdminWidgetApiController {

    private final TeamRequestService teamRequestService;
    private final String adminApiKey;

    public AdminWidgetApiController(
            TeamRequestService teamRequestService,
            @Value("${app.admin-api-key}") String adminApiKey
    ) {
        this.teamRequestService = teamRequestService;
        this.adminApiKey = adminApiKey;
    }

    @PostMapping
    public ResponseEntity<AdminWidgetRegistrationResponse> registerWidget(
            @RequestHeader("X-Admin-Api-Key") String providedAdminApiKey,
            @Valid @RequestBody AdminWidgetRegistrationRequest request
    ) {
        if (!Objects.equals(adminApiKey, providedAdminApiKey)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin API key");
        }

        TeamRequest teamRequest = teamRequestService.registerWidget(request);
        return ResponseEntity.ok(toResponse(teamRequest));
    }

    private AdminWidgetRegistrationResponse toResponse(TeamRequest teamRequest) {
        String slug = teamRequest.getSlug();
        return new AdminWidgetRegistrationResponse(
                slug,
                teamRequest.getTeamName(),
                teamRequest.getEmbedPagePath(),
                "/lead/requests/" + slug + "/login",
                "/lead/requests/" + slug,
                "/api/widgets/" + slug,
                "<script src=\"/widgets.embed.js\" data-team-widget=\"" + slug + "\"></script>"
        );
    }
}
