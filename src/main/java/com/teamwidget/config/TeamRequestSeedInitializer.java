package com.teamwidget.config;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.repository.TeamRequestRepository;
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
        teamRequest.setSlug(seedProperties.getSlug());
        teamRequest.setEmbedPagePath(seedProperties.getEmbedPagePath());
        teamRequest.setLeadApiKey(seedProperties.getLeadApiKey());
        teamRequest.setProductName(seedProperties.getProductName());
        teamRequest.setProductTagline(seedProperties.getProductTagline());
        teamRequest.setTeamName(seedProperties.getTeamName());
        teamRequest.setRequestTitle(seedProperties.getRequestTitle());
        teamRequest.setRequestSummary(seedProperties.getRequestSummary());
        teamRequest.setProductDescription(seedProperties.getProductDescription());
        teamRequest.setRequestDetails(seedProperties.getRequestDetails());
        teamRequest.setTechnologyStack(seedProperties.getTechnologyStack());
        teamRequest.setSkillRequirements(seedProperties.getSkillRequirements());
        teamRequest.setSkillPassingScore(seedProperties.getSkillPassingScore());
        teamRequest.setProductStage(seedProperties.getProductStage());
        teamRequest.setCommitmentLabel(seedProperties.getCommitmentLabel());
        teamRequest.setRequestedSlots(seedProperties.getRequestedSlots());
        teamRequest.setStatus(seedProperties.getStatus());
        teamRequest.setButtonLabel(seedProperties.getButtonLabel());
        teamRequest.setMessengerLabel(seedProperties.getMessengerLabel());
        teamRequest.setPortfolioPlaceholder(seedProperties.getPortfolioPlaceholder());
        teamRequest.setExperienceLevelEnabled(seedProperties.isExperienceLevelEnabled());
        teamRequest.setExperienceLevelOptions(seedProperties.getExperienceLevelOptions());
        teamRequest.setStatusRecoveryByEmailEnabled(seedProperties.isStatusRecoveryByEmailEnabled());
        repository.save(teamRequest);
    }

    private void updateRegisteredWidgetSettings(TeamRequest teamRequest) {
        teamRequest.setEmbedPagePath(seedProperties.getEmbedPagePath());
        teamRequest.setLeadApiKey(seedProperties.getLeadApiKey());
        teamRequest.setTeamName(seedProperties.getTeamName());
        updateSeedContent(teamRequest);
        repository.save(teamRequest);
    }

    private void updateSeedContent(TeamRequest teamRequest) {
        teamRequest.setProductName(seedProperties.getProductName());
        teamRequest.setProductTagline(seedProperties.getProductTagline());
        teamRequest.setRequestTitle(seedProperties.getRequestTitle());
        teamRequest.setRequestSummary(seedProperties.getRequestSummary());
        teamRequest.setProductDescription(seedProperties.getProductDescription());
        teamRequest.setRequestDetails(seedProperties.getRequestDetails());
        teamRequest.setTechnologyStack(seedProperties.getTechnologyStack());
        teamRequest.setSkillRequirements(seedProperties.getSkillRequirements());
        teamRequest.setSkillPassingScore(seedProperties.getSkillPassingScore());
        teamRequest.setProductStage(seedProperties.getProductStage());
        teamRequest.setCommitmentLabel(seedProperties.getCommitmentLabel());
        teamRequest.setRequestedSlots(seedProperties.getRequestedSlots());
        teamRequest.setStatus(seedProperties.getStatus());
        teamRequest.setButtonLabel(seedProperties.getButtonLabel());
        teamRequest.setMessengerLabel(seedProperties.getMessengerLabel());
        teamRequest.setPortfolioPlaceholder(seedProperties.getPortfolioPlaceholder());
        teamRequest.setExperienceLevelEnabled(seedProperties.isExperienceLevelEnabled());
        teamRequest.setExperienceLevelOptions(seedProperties.getExperienceLevelOptions());
        teamRequest.setStatusRecoveryByEmailEnabled(seedProperties.isStatusRecoveryByEmailEnabled());
    }
}
