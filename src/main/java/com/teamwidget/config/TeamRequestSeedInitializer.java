package com.teamwidget.config;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.repository.TeamRequestRepository;
import com.teamwidget.util.TextEncodingSupport;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TeamRequestSeedInitializer implements CommandLineRunner {

    private final TeamRequestRepository repository;
    private final TeamRequestSeedProperties seedProperties;

    public TeamRequestSeedInitializer(TeamRequestRepository repository, TeamRequestSeedProperties seedProperties) {
        this.repository = repository;
        this.seedProperties = seedProperties;
    }

    @Override
    public void run(String... args) {
        if (!seedProperties.isEnabled()) {
            return;
        }

        repository.findBySlug(seedProperties.getSlug()).ifPresentOrElse(
                this::updateRegisteredWidgetSettings,
                this::createSeedRequest
        );
    }

    private void createSeedRequest() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSlug(text(seedProperties.getSlug()));
        teamRequest.setEmbedPagePath(text(seedProperties.getEmbedPagePath()));
        teamRequest.setLeadApiKey(text(seedProperties.getLeadApiKey()));
        teamRequest.setProductName(text(seedProperties.getProductName()));
        teamRequest.setProductTagline(text(seedProperties.getProductTagline()));
        teamRequest.setTeamName(text(seedProperties.getTeamName()));
        teamRequest.setRequestTitle(text(seedProperties.getRequestTitle()));
        teamRequest.setRequestSummary(text(seedProperties.getRequestSummary()));
        teamRequest.setProductDescription(text(seedProperties.getProductDescription()));
        teamRequest.setRequestDetails(text(seedProperties.getRequestDetails()));
        teamRequest.setTechnologyStack(text(seedProperties.getTechnologyStack()));
        teamRequest.setSkillRequirements(text(seedProperties.getSkillRequirements()));
        teamRequest.setSkillPassingScore(seedProperties.getSkillPassingScore());
        teamRequest.setProductStage(text(seedProperties.getProductStage()));
        teamRequest.setCommitmentLabel(text(seedProperties.getCommitmentLabel()));
        teamRequest.setRequestedSlots(seedProperties.getRequestedSlots());
        teamRequest.setStatus(seedProperties.getStatus());
        teamRequest.setPlacement(seedProperties.getPlacement());
        teamRequest.setButtonLabel(text(seedProperties.getButtonLabel()));
        teamRequest.setMessengerLabel(text(seedProperties.getMessengerLabel()));
        teamRequest.setPortfolioPlaceholder(text(seedProperties.getPortfolioPlaceholder()));
        teamRequest.setExperienceLevelEnabled(seedProperties.isExperienceLevelEnabled());
        teamRequest.setExperienceLevelOptions(text(seedProperties.getExperienceLevelOptions()));
        teamRequest.setStatusRecoveryByEmailEnabled(seedProperties.isStatusRecoveryByEmailEnabled());
        repository.save(teamRequest);
    }

    private void updateRegisteredWidgetSettings(TeamRequest teamRequest) {
        teamRequest.setEmbedPagePath(text(seedProperties.getEmbedPagePath()));
        teamRequest.setLeadApiKey(text(seedProperties.getLeadApiKey()));
        teamRequest.setTeamName(text(seedProperties.getTeamName()));
        teamRequest.setPlacement(seedProperties.getPlacement());
        updateSeedContent(teamRequest);
        repository.save(teamRequest);
    }

    private void updateSeedContent(TeamRequest teamRequest) {
        teamRequest.setProductName(text(seedProperties.getProductName()));
        teamRequest.setProductTagline(text(seedProperties.getProductTagline()));
        teamRequest.setRequestTitle(text(seedProperties.getRequestTitle()));
        teamRequest.setRequestSummary(text(seedProperties.getRequestSummary()));
        teamRequest.setProductDescription(text(seedProperties.getProductDescription()));
        teamRequest.setRequestDetails(text(seedProperties.getRequestDetails()));
        teamRequest.setTechnologyStack(text(seedProperties.getTechnologyStack()));
        teamRequest.setSkillRequirements(text(seedProperties.getSkillRequirements()));
        teamRequest.setSkillPassingScore(seedProperties.getSkillPassingScore());
        teamRequest.setProductStage(text(seedProperties.getProductStage()));
        teamRequest.setCommitmentLabel(text(seedProperties.getCommitmentLabel()));
        teamRequest.setRequestedSlots(seedProperties.getRequestedSlots());
        teamRequest.setStatus(seedProperties.getStatus());
        teamRequest.setButtonLabel(text(seedProperties.getButtonLabel()));
        teamRequest.setMessengerLabel(text(seedProperties.getMessengerLabel()));
        teamRequest.setPortfolioPlaceholder(text(seedProperties.getPortfolioPlaceholder()));
        teamRequest.setExperienceLevelEnabled(seedProperties.isExperienceLevelEnabled());
        teamRequest.setExperienceLevelOptions(text(seedProperties.getExperienceLevelOptions()));
        teamRequest.setStatusRecoveryByEmailEnabled(seedProperties.isStatusRecoveryByEmailEnabled());
    }

    private String text(String value) {
        return TextEncodingSupport.repairMojibake(value);
    }
}
