package com.teamwidget.controller;

import com.teamwidget.model.CandidateApplication;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.ApplicationFormValidator;
import com.teamwidget.service.CandidateApplicationService;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.ApplicationForm;
import com.teamwidget.web.WidgetApplicationResponse;
import com.teamwidget.web.WidgetApplicationStatusResponse;
import com.teamwidget.web.WidgetSkillCriterionResponse;
import com.teamwidget.web.WidgetViewResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WidgetEmbedController {

    private final TeamRequestService teamRequestService;
    private final CandidateApplicationService candidateApplicationService;
    private final ApplicationFormValidator applicationFormValidator;

    public WidgetEmbedController(
            TeamRequestService teamRequestService,
            CandidateApplicationService candidateApplicationService,
            ApplicationFormValidator applicationFormValidator
    ) {
        this.teamRequestService = teamRequestService;
        this.candidateApplicationService = candidateApplicationService;
        this.applicationFormValidator = applicationFormValidator;
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}", produces = "application/json;charset=UTF-8")
    public WidgetViewResponse widgetData(@PathVariable String slug) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        return new WidgetViewResponse(
                teamRequest.getSlug(),
                teamRequest.getTeamName(),
                teamRequest.getRequestTitle(),
                teamRequest.getRequestSummary(),
                teamRequest.getRequestDetails(),
                teamRequest.getCommitmentLabel(),
                teamRequest.getRequestedSlots(),
                teamRequest.getStatus().getLabel(),
                teamRequest.getStatus().getCssModifier(),
                teamRequest.getStatus().isRequestVisible(),
                teamRequest.getStatus().isAcceptingApplications(),
                teamRequest.getStatus().isPaused(),
                teamRequest.getButtonLabel(),
                teamRequest.getMessengerLabel(),
                teamRequest.getPortfolioPlaceholder(),
                teamRequest.isExperienceLevelEnabled(),
                teamRequest.getExperienceLevelOptionList(),
                teamRequest.isStatusRecoveryByEmailEnabled(),
                "/requests/" + teamRequest.getSlug() + "/apply",
                "/lead/requests/" + teamRequest.getSlug() + "/login",
                teamRequest.getTechnologyTags(),
                teamRequest.getSkillCriteria().stream()
                        .map(criterion -> new WidgetSkillCriterionResponse(criterion.name(), criterion.weight()))
                        .toList()
        );
    }

    @ResponseBody
    @PostMapping(value = "/api/widgets/{slug}/applications", consumes = "application/json", produces = "application/json;charset=UTF-8")
    public ResponseEntity<WidgetApplicationResponse> submitWidgetApplication(
            @PathVariable String slug,
            @Valid @RequestBody ApplicationForm applicationForm,
            BindingResult bindingResult
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamRequest.getStatus().isAcceptingApplications()) {
            return ResponseEntity.badRequest().body(
                    new WidgetApplicationResponse(false, null, null, null, null, null, List.of("Заявки сейчас не принимаются."))
            );
        }

        applicationFormValidator.validateExperienceLevel(teamRequest, applicationForm, bindingResult);
        if (bindingResult.hasErrors()) {
            List<String> errors = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getDefaultMessage() == null ? error.getField() : error.getDefaultMessage())
                    .toList();
            return ResponseEntity.badRequest().body(new WidgetApplicationResponse(false, null, null, null, null, null, errors));
        }

        CandidateApplication application = candidateApplicationService.createApplication(teamRequest, applicationForm);
        return ResponseEntity.ok(new WidgetApplicationResponse(
                true,
                null,
                application.getId(),
                application.getTrackingToken(),
                application.getStatus().name(),
                application.getStatus().getLabel(),
                List.of()
        ));
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}/applications/{trackingToken}/status", produces = "application/json;charset=UTF-8")
    public WidgetApplicationStatusResponse applicationStatus(@PathVariable String slug, @PathVariable String trackingToken) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        CandidateApplication application = candidateApplicationService.getByTrackingToken(teamRequest, trackingToken);
        return new WidgetApplicationStatusResponse(
                true,
                application.getStatus().name(),
                application.getStatus().getLabel(),
                application.getFullName(),
                application.getCreatedAtLabel()
        );
    }

    @ResponseBody
    @GetMapping(value = "/api/widgets/{slug}/applications/status-by-email", produces = "application/json;charset=UTF-8")
    public WidgetApplicationStatusResponse applicationStatusByEmail(@PathVariable String slug, @RequestParam String email) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamRequest.isStatusRecoveryByEmailEnabled()) {
            return new WidgetApplicationStatusResponse(false, null, null, null, null);
        }

        return candidateApplicationService.findLatestByEmail(teamRequest, email)
                .map(application -> new WidgetApplicationStatusResponse(
                        true,
                        application.getStatus().name(),
                        application.getStatus().getLabel(),
                        application.getFullName(),
                        application.getCreatedAtLabel()
                ))
                .orElseGet(() -> new WidgetApplicationStatusResponse(false, null, null, null, null));
    }
}
