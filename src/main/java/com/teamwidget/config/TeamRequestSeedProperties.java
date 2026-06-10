package com.teamwidget.config;

import com.teamwidget.model.RequestStatus;
import com.teamwidget.model.RequestPlacement;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.seed")
public class TeamRequestSeedProperties {

    private boolean enabled = true;
    private String slug;
    private String embedPagePath;
    private String leadApiKey;
    private String productName;
    private String productTagline;
    private String teamName;
    private String requestTitle;
    private String requestSummary;
    private String productDescription;
    private String requestDetails;
    private String technologyStack;
    private String skillRequirements;
    private Integer skillPassingScore;
    private String productStage;
    private String commitmentLabel;
    private Integer requestedSlots;
    private RequestStatus status = RequestStatus.OPEN;
    private RequestPlacement placement = RequestPlacement.EMBEDDED;
    private String buttonLabel;
    private String messengerLabel = "Telegram";
    private String portfolioPlaceholder = "https://github.com/username";
    private boolean experienceLevelEnabled = true;
    private String experienceLevelOptions = "Junior, Junior+ / Middle-, Middle, Middle+ / Senior";
    private boolean statusRecoveryByEmailEnabled = true;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getEmbedPagePath() {
        return embedPagePath;
    }

    public void setEmbedPagePath(String embedPagePath) {
        this.embedPagePath = embedPagePath;
    }

    public String getLeadApiKey() {
        return leadApiKey;
    }

    public void setLeadApiKey(String leadApiKey) {
        this.leadApiKey = leadApiKey;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductTagline() {
        return productTagline;
    }

    public void setProductTagline(String productTagline) {
        this.productTagline = productTagline;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getRequestTitle() {
        return requestTitle;
    }

    public void setRequestTitle(String requestTitle) {
        this.requestTitle = requestTitle;
    }

    public String getRequestSummary() {
        return requestSummary;
    }

    public void setRequestSummary(String requestSummary) {
        this.requestSummary = requestSummary;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getRequestDetails() {
        return requestDetails;
    }

    public void setRequestDetails(String requestDetails) {
        this.requestDetails = requestDetails;
    }

    public String getTechnologyStack() {
        return technologyStack;
    }

    public void setTechnologyStack(String technologyStack) {
        this.technologyStack = technologyStack;
    }

    public String getSkillRequirements() {
        return skillRequirements;
    }

    public void setSkillRequirements(String skillRequirements) {
        this.skillRequirements = skillRequirements;
    }

    public Integer getSkillPassingScore() {
        return skillPassingScore;
    }

    public void setSkillPassingScore(Integer skillPassingScore) {
        this.skillPassingScore = skillPassingScore;
    }

    public String getProductStage() {
        return productStage;
    }

    public void setProductStage(String productStage) {
        this.productStage = productStage;
    }

    public String getCommitmentLabel() {
        return commitmentLabel;
    }

    public void setCommitmentLabel(String commitmentLabel) {
        this.commitmentLabel = commitmentLabel;
    }

    public Integer getRequestedSlots() {
        return requestedSlots;
    }

    public void setRequestedSlots(Integer requestedSlots) {
        this.requestedSlots = requestedSlots;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public RequestPlacement getPlacement() {
        return placement;
    }

    public void setPlacement(RequestPlacement placement) {
        this.placement = placement;
    }

    public String getButtonLabel() {
        return buttonLabel;
    }

    public void setButtonLabel(String buttonLabel) {
        this.buttonLabel = buttonLabel;
    }

    public String getMessengerLabel() {
        return messengerLabel;
    }

    public void setMessengerLabel(String messengerLabel) {
        this.messengerLabel = messengerLabel;
    }

    public String getPortfolioPlaceholder() {
        return portfolioPlaceholder;
    }

    public void setPortfolioPlaceholder(String portfolioPlaceholder) {
        this.portfolioPlaceholder = portfolioPlaceholder;
    }

    public boolean isExperienceLevelEnabled() {
        return experienceLevelEnabled;
    }

    public void setExperienceLevelEnabled(boolean experienceLevelEnabled) {
        this.experienceLevelEnabled = experienceLevelEnabled;
    }

    public String getExperienceLevelOptions() {
        return experienceLevelOptions;
    }

    public void setExperienceLevelOptions(String experienceLevelOptions) {
        this.experienceLevelOptions = experienceLevelOptions;
    }

    public boolean isStatusRecoveryByEmailEnabled() {
        return statusRecoveryByEmailEnabled;
    }

    public void setStatusRecoveryByEmailEnabled(boolean statusRecoveryByEmailEnabled) {
        this.statusRecoveryByEmailEnabled = statusRecoveryByEmailEnabled;
    }
}
