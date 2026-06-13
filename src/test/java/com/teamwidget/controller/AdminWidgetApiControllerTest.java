package com.teamwidget.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.AdminWidgetRegistrationRequest;
import com.teamwidget.web.AdminWidgetRegistrationResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class AdminWidgetApiControllerTest {

    @Mock
    private TeamRequestService teamRequestService;

    private AdminWidgetApiController controller;

    @BeforeEach
    void setUp() {
        controller = new AdminWidgetApiController(teamRequestService, "secret-admin-key");
    }

    @Test
    void registerWidgetRejectsWrongAdminKey() {
        AdminWidgetRegistrationRequest request = new AdminWidgetRegistrationRequest();
        request.setSlug("backend-team");
        request.setTeamName("Backend Team");
        request.setLeadApiKey("lead-key");

        assertThatThrownBy(() -> controller.registerWidget("wrong-key", request))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(exception -> assertThat(((ResponseStatusException) exception).getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED));
    }

    @Test
    void registerWidgetReturnsEmbedSnippet() {
        AdminWidgetRegistrationRequest request = new AdminWidgetRegistrationRequest();
        request.setSlug("backend-team");
        request.setTeamName("Backend Team");
        request.setLeadApiKey("lead-key");

        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSlug("backend-team");
        teamRequest.setTeamName("Backend Team");
        teamRequest.setEmbedPagePath("/pages/backend.html");

        when(teamRequestService.registerWidget(request)).thenReturn(teamRequest);

        ResponseEntity<AdminWidgetRegistrationResponse> response = controller.registerWidget("secret-admin-key", request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().widgetDataUrl()).isEqualTo("/api/widgets/backend-team");
        assertThat(response.getBody().scriptSnippet()).isEqualTo("<script src=\"/widgets.embed.js\" data-team-widget=\"backend-team\"></script>");
    }
}
