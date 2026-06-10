package com.teamwidget.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "team_requests")
public class TeamRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String slug;

    @Column(nullable = false, length = 220, columnDefinition = "VARCHAR(220) DEFAULT '/pages/widget-demo.html'")
    private String embedPagePath = "/pages/widget-demo.html";

    @Column(nullable = false, length = 160, columnDefinition = "VARCHAR(160) DEFAULT 'change-me-teamlead-key'")
    private String leadApiKey = "change-me-teamlead-key";

    @Column(nullable = false, length = 160)
    private String productName;

    @Column(nullable = false, length = 220)
    private String productTagline;

    @Column(nullable = false, length = 160)
    private String teamName;

    @Column(nullable = false, length = 220)
    private String requestTitle;

    @Column(nullable = false, length = 400)
    private String requestSummary;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String productDescription;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String requestDetails;

    @Column(nullable = false, length = 400)
    private String technologyStack;

    @Column(length = 600)
    private String skillRequirements;

    @Column
    private Integer skillPassingScore = 60;

    @Column(nullable = false, length = 120)
    private String productStage;

    @Column(nullable = false, length = 120)
    private String commitmentLabel;

    @Column(nullable = false)
    private Integer requestedSlots;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private RequestStatus status = RequestStatus.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40, columnDefinition = "VARCHAR(40) DEFAULT 'EMBEDDED'")
    private RequestPlacement placement = RequestPlacement.EMBEDDED;

    @Column(nullable = false, length = 120)
    private String buttonLabel = "Откликнуться";

    @Column(nullable = false, length = 80, columnDefinition = "VARCHAR(80) DEFAULT 'Telegram'")
    private String messengerLabel = "Telegram";

    @Column(nullable = false, length = 180, columnDefinition = "VARCHAR(180) DEFAULT 'https://github.com/username'")
    private String portfolioPlaceholder = "https://github.com/username";

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean experienceLevelEnabled = true;

    @Column(nullable = false, length = 600, columnDefinition = "VARCHAR(600) DEFAULT 'Junior, Junior+ / Middle-, Middle, Middle+ / Senior'")
    private String experienceLevelOptions = "Junior, Junior+ / Middle-, Middle, Middle+ / Senior";

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean statusRecoveryByEmailEnabled = true;

    public List<String> getTechnologyTags() {
        return Arrays.stream(technologyStack.split(","))
                .map(String::trim)
                .filter(tag -> !tag.isBlank())
                .collect(Collectors.toList());
    }

    public List<SkillCriterion> getSkillCriteria() {
        String requirements = skillRequirements == null ? "" : skillRequirements;
        return Arrays.stream(requirements.split(","))
                .map(String::trim)
                .filter(requirement -> !requirement.isBlank())
                .map(SkillCriterion::from)
                .collect(Collectors.toList());
    }

    public List<String> getExperienceLevelOptionList() {
        return Arrays.stream(getExperienceLevelOptions().split(","))
                .map(String::trim)
                .filter(option -> !option.isBlank())
                .collect(Collectors.toList());
    }

    public int getMaxSkillScore() {
        return getSkillCriteria().stream()
                .mapToInt(criterion -> criterion.weight() * 10)
                .sum();
    }

    public int getEffectiveSkillPassingScore() {
        return skillPassingScore == null ? 0 : skillPassingScore;
    }

    public String getDashboardTitle() {
        return "Панель тимлида | " + productName;
    }

    public String getStatusPillClass() {
        RequestStatus currentStatus = status == null ? RequestStatus.OPEN : status;
        return "status-pill status-pill--" + currentStatus.getCssModifier();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getEmbedPagePath() {
        return embedPagePath == null || embedPagePath.isBlank() ? "/pages/" + slug + ".html" : embedPagePath;
    }

    public void setEmbedPagePath(String embedPagePath) {
        this.embedPagePath = embedPagePath == null || embedPagePath.isBlank() ? "/pages/" + slug + ".html" : embedPagePath;
    }

    public String getLeadApiKey() {
        return leadApiKey;
    }

    public void setLeadApiKey(String leadApiKey) {
        this.leadApiKey = leadApiKey == null || leadApiKey.isBlank() ? "change-me-teamlead-key" : leadApiKey;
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
        return status == null ? RequestStatus.OPEN : status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public RequestPlacement getPlacement() {
        return placement == null ? RequestPlacement.EMBEDDED : placement;
    }

    public void setPlacement(RequestPlacement placement) {
        this.placement = placement == null ? RequestPlacement.EMBEDDED : placement;
    }

    public String getButtonLabel() {
        return buttonLabel;
    }

    public void setButtonLabel(String buttonLabel) {
        this.buttonLabel = buttonLabel;
    }

    public String getMessengerLabel() {
        return messengerLabel == null || messengerLabel.isBlank() ? "Telegram" : messengerLabel;
    }

    public void setMessengerLabel(String messengerLabel) {
        this.messengerLabel = messengerLabel == null || messengerLabel.isBlank() ? "Telegram" : messengerLabel.trim();
    }

    public String getPortfolioPlaceholder() {
        return portfolioPlaceholder == null || portfolioPlaceholder.isBlank()
                ? "https://github.com/username"
                : portfolioPlaceholder;
    }

    public void setPortfolioPlaceholder(String portfolioPlaceholder) {
        this.portfolioPlaceholder = portfolioPlaceholder == null || portfolioPlaceholder.isBlank()
                ? "https://github.com/username"
                : portfolioPlaceholder.trim();
    }

    public boolean isExperienceLevelEnabled() {
        return experienceLevelEnabled == null || experienceLevelEnabled;
    }

    public void setExperienceLevelEnabled(Boolean experienceLevelEnabled) {
        this.experienceLevelEnabled = experienceLevelEnabled == null || experienceLevelEnabled;
    }

    public String getExperienceLevelOptions() {
        return experienceLevelOptions == null || experienceLevelOptions.isBlank()
                ? "Junior, Junior+ / Middle-, Middle, Middle+ / Senior"
                : experienceLevelOptions;
    }

    public void setExperienceLevelOptions(String experienceLevelOptions) {
        this.experienceLevelOptions = experienceLevelOptions == null || experienceLevelOptions.isBlank()
                ? "Junior, Junior+ / Middle-, Middle, Middle+ / Senior"
                : experienceLevelOptions.trim();
    }

    public boolean isStatusRecoveryByEmailEnabled() {
        return statusRecoveryByEmailEnabled == null || statusRecoveryByEmailEnabled;
    }

    public void setStatusRecoveryByEmailEnabled(Boolean statusRecoveryByEmailEnabled) {
        this.statusRecoveryByEmailEnabled = statusRecoveryByEmailEnabled == null || statusRecoveryByEmailEnabled;
    }

    public record SkillCriterion(String name, int weight) {

        static SkillCriterion from(String requirement) {
            String[] parts = requirement.split(":", 2);
            String name = parts[0].trim();
            int weight = 1;
            if (parts.length > 1) {
                try {
                    weight = Math.max(1, Integer.parseInt(parts[1].trim()));
                } catch (NumberFormatException ignored) {
                    weight = 1;
                }
            }
            return new SkillCriterion(name, weight);
        }
    }
}
