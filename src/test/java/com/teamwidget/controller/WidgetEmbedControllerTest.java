package com.teamwidget.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.teamwidget.model.RequestStatus;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.ApplicationFormValidator;
import com.teamwidget.service.CandidateApplicationService;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.ApplicationForm;
import com.teamwidget.web.WidgetApplicationResponse;
import com.teamwidget.web.WidgetApplicationStatusResponse;
import com.teamwidget.web.WidgetViewResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

@ExtendWith(MockitoExtension.class)
class WidgetEmbedControllerTest {

    @Mock
    private TeamRequestService teamRequestService;

    @Mock
    private CandidateApplicationService candidateApplicationService;

    @Mock
    private ApplicationFormValidator applicationFormValidator;

    private WidgetEmbedController controller;

    @BeforeEach
    void setUp() {
        controller = new WidgetEmbedController(teamRequestService, candidateApplicationService, applicationFormValidator);
    }

    @Test
    void submitWidgetApplicationRejectsRequestsWhenApplicationsClosed() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSlug("backend-team");
        teamRequest.setStatus(RequestStatus.PAUSED);

        when(teamRequestService.getBySlug("backend-team")).thenReturn(teamRequest);

        ApplicationForm applicationForm = new ApplicationForm();
        BindingResult bindingResult = new BeanPropertyBindingResult(applicationForm, "applicationForm");

        ResponseEntity<WidgetApplicationResponse> response =
                controller.submitWidgetApplication("backend-team", applicationForm, bindingResult);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().errors()).containsExactly("Заявки сейчас не принимаются.");
        verifyNoInteractions(applicationFormValidator, candidateApplicationService);
    }

    @Test
    void widgetDataMapsWidgetFields() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSlug("backend-team");
        teamRequest.setTeamName("Backend Team");
        teamRequest.setRequestTitle("Ищем backend-разработчика");
        teamRequest.setRequestSummary("Нужен человек на API и интеграции.");
        teamRequest.setRequestDetails("Работа с сервисами, базой и внутренними инструментами.");
        teamRequest.setCommitmentLabel("10 часов в неделю");
        teamRequest.setRequestedSlots(2);
        teamRequest.setStatus(RequestStatus.OPEN);
        teamRequest.setButtonLabel("Подать заявку");
        teamRequest.setMessengerLabel("Telegram");
        teamRequest.setPortfolioPlaceholder("https://github.com/example");
        teamRequest.setTechnologyStack("Java, Spring Boot");
        teamRequest.setSkillRequirements("Java:2, Spring Boot:1");

        when(teamRequestService.getBySlug("backend-team")).thenReturn(teamRequest);

        WidgetViewResponse response = controller.widgetData("backend-team");

        assertThat(response.slug()).isEqualTo("backend-team");
        assertThat(response.teamName()).isEqualTo("Backend Team");
        assertThat(response.acceptingApplications()).isTrue();
        assertThat(response.applyUrl()).isEqualTo("/requests/backend-team/apply");
        assertThat(response.leadLoginUrl()).isEqualTo("/lead/requests/backend-team/login");
        assertThat(response.technologyTags()).containsExactly("Java", "Spring Boot");
        assertThat(response.skillCriteria()).hasSize(2);
    }

    @Test
    void applicationStatusByEmailReturnsNotFoundWhenRecoveryDisabled() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setStatusRecoveryByEmailEnabled(false);

        when(teamRequestService.getBySlug("backend-team")).thenReturn(teamRequest);

        WidgetApplicationStatusResponse response = controller.applicationStatusByEmail("backend-team", "ivan@example.com");

        assertThat(response.found()).isFalse();
        assertThat(response.status()).isNull();
        verifyNoInteractions(candidateApplicationService);
    }
}
