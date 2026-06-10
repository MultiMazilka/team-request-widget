package com.teamwidget.service;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.repository.TeamRequestRepository;
import com.teamwidget.util.TextEncodingSupport;
import com.teamwidget.web.AdminWidgetRegistrationRequest;
import com.teamwidget.web.TeamRequestForm;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TeamRequestService {

    private final TeamRequestRepository teamRequestRepository;

    public TeamRequestService(TeamRequestRepository teamRequestRepository) {
        this.teamRequestRepository = teamRequestRepository;
    }

    public TeamRequest getBySlug(String slug) {
        return teamRequestRepository.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team request not found"));
    }

    public TeamRequest getByEmbedPagePath(String embedPagePath) {
        return teamRequestRepository.findByEmbedPagePath(embedPagePath)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Embedded page not registered"));
    }

    public TeamRequest registerWidget(AdminWidgetRegistrationRequest request) {
        TeamRequest teamRequest = teamRequestRepository.findBySlug(normalizeSlug(request.getSlug()))
                .orElseGet(TeamRequest::new);

        if (teamRequest.getSlug() == null) {
            teamRequest.setSlug(normalizeSlug(request.getSlug()));
            fillDefaultWidgetContent(teamRequest, request);
        }

        teamRequest.setTeamName(text(request.getTeamName()).trim());
        teamRequest.setLeadApiKey(text(request.getLeadApiKey()).trim());
        teamRequest.setEmbedPagePath(defaultIfBlank(text(request.getEmbedPagePath()), "/embedded/" + teamRequest.getSlug()));
        if (!isBlank(request.getProductName())) {
            teamRequest.setProductName(text(request.getProductName()).trim());
        }
        if (!isBlank(request.getProductTagline())) {
            teamRequest.setProductTagline(text(request.getProductTagline()).trim());
        }
        return teamRequestRepository.save(teamRequest);
    }

    public void fillForm(TeamRequest teamRequest, TeamRequestForm requestForm) {
        requestForm.setProductName(teamRequest.getProductName());
        requestForm.setProductTagline(teamRequest.getProductTagline());
        requestForm.setTeamName(teamRequest.getTeamName());
        requestForm.setRequestTitle(teamRequest.getRequestTitle());
        requestForm.setRequestSummary(teamRequest.getRequestSummary());
        requestForm.setProductDescription(teamRequest.getProductDescription());
        requestForm.setRequestDetails(teamRequest.getRequestDetails());
        requestForm.setTechnologyStack(teamRequest.getTechnologyStack());
        requestForm.setSkillRequirements(teamRequest.getSkillRequirements());
        requestForm.setSkillPassingScore(teamRequest.getSkillPassingScore());
        requestForm.setProductStage(teamRequest.getProductStage());
        requestForm.setCommitmentLabel(teamRequest.getCommitmentLabel());
        requestForm.setRequestedSlots(teamRequest.getRequestedSlots());
        requestForm.setStatus(teamRequest.getStatus());
        requestForm.setPlacement(teamRequest.getPlacement());
        requestForm.setButtonLabel(teamRequest.getButtonLabel());
        requestForm.setMessengerLabel(teamRequest.getMessengerLabel());
        requestForm.setPortfolioPlaceholder(teamRequest.getPortfolioPlaceholder());
        requestForm.setExperienceLevelEnabled(teamRequest.isExperienceLevelEnabled());
        requestForm.setExperienceLevelOptions(teamRequest.getExperienceLevelOptions());
        requestForm.setStatusRecoveryByEmailEnabled(teamRequest.isStatusRecoveryByEmailEnabled());
    }

    public TeamRequest update(TeamRequest teamRequest, TeamRequestForm requestForm) {
        teamRequest.setProductName(text(requestForm.getProductName()));
        teamRequest.setProductTagline(text(requestForm.getProductTagline()));
        teamRequest.setRequestTitle(text(requestForm.getRequestTitle()));
        teamRequest.setRequestSummary(text(requestForm.getRequestSummary()));
        teamRequest.setProductDescription(text(requestForm.getProductDescription()));
        teamRequest.setRequestDetails(text(requestForm.getRequestDetails()));
        teamRequest.setTechnologyStack(text(requestForm.getTechnologyStack()));
        teamRequest.setSkillRequirements(text(requestForm.getSkillRequirements()));
        teamRequest.setSkillPassingScore(requestForm.getSkillPassingScore());
        teamRequest.setProductStage(text(requestForm.getProductStage()));
        teamRequest.setCommitmentLabel(text(requestForm.getCommitmentLabel()));
        teamRequest.setRequestedSlots(requestForm.getRequestedSlots());
        teamRequest.setStatus(requestForm.getStatus());
        teamRequest.setPlacement(requestForm.getPlacement());
        teamRequest.setButtonLabel(text(requestForm.getButtonLabel()));
        teamRequest.setMessengerLabel(text(requestForm.getMessengerLabel()));
        teamRequest.setPortfolioPlaceholder(text(requestForm.getPortfolioPlaceholder()));
        teamRequest.setExperienceLevelEnabled(requestForm.getExperienceLevelEnabled());
        teamRequest.setExperienceLevelOptions(text(requestForm.getExperienceLevelOptions()));
        teamRequest.setStatusRecoveryByEmailEnabled(requestForm.getStatusRecoveryByEmailEnabled());
        return teamRequestRepository.save(teamRequest);
    }

    private void fillDefaultWidgetContent(TeamRequest teamRequest, AdminWidgetRegistrationRequest request) {
        String productName = defaultIfBlank(text(request.getProductName()), text(request.getTeamName()));
        teamRequest.setProductName(productName);
        teamRequest.setProductTagline(defaultIfBlank(text(request.getProductTagline()), "Командный виджет набора кандидатов"));
        teamRequest.setRequestTitle("Открыт набор в команду");
        teamRequest.setRequestSummary("Команда принимает заявки кандидатов через embedded-виджет.");
        teamRequest.setProductDescription("Администратор сайта зарегистрировал виджет для команды. Тимлид может уточнить описание в панели управления.");
        teamRequest.setRequestDetails("Опишите задачу, формат работы и ожидания от кандидата.");
        teamRequest.setTechnologyStack("Java, Spring Boot");
        teamRequest.setSkillRequirements("Java:1");
        teamRequest.setSkillPassingScore(5);
        teamRequest.setProductStage("Не указано");
        teamRequest.setCommitmentLabel("По договорённости");
        teamRequest.setRequestedSlots(1);
        teamRequest.setButtonLabel("Перейти к заявке");
        teamRequest.setMessengerLabel("Telegram");
        teamRequest.setPortfolioPlaceholder("https://github.com/username");
        teamRequest.setExperienceLevelEnabled(true);
        teamRequest.setExperienceLevelOptions("Junior, Junior+ / Middle-, Middle, Middle+ / Senior");
        teamRequest.setStatusRecoveryByEmailEnabled(true);
    }

    private String normalizeSlug(String slug) {
        return slug.trim().toLowerCase();
    }

    private String defaultIfBlank(String value, String defaultValue) {
        return isBlank(value) ? defaultValue : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private String text(String value) {
        return TextEncodingSupport.repairMojibake(value);
    }
}
