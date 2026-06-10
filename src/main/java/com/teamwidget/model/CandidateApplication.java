package com.teamwidget.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Entity
@Table(name = "candidate_applications")
public class CandidateApplication {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "team_request_id", nullable = false)
    private TeamRequest teamRequest;

    @Column(nullable = false, length = 160)
    private String fullName;

    @Column(nullable = false, length = 160)
    private String email;

    @Column(length = 80)
    private String telegram;

    @Column(nullable = false, length = 80)
    private String experienceLevel;

    @Column(length = 300)
    private String portfolioUrl;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String motivation;

    @Column(length = 1000)
    private String skillScores;

    @Column
    private Integer weightedSkillScore;

    @Column
    private Boolean passedSkillFilter;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40, columnDefinition = "VARCHAR(40) DEFAULT 'PENDING'")
    private ApplicationStatus status = ApplicationStatus.PENDING;

    @Column(unique = true, length = 80)
    private String trackingToken;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (status == null) {
            status = ApplicationStatus.PENDING;
        }
        if (trackingToken == null || trackingToken.isBlank()) {
            trackingToken = UUID.randomUUID().toString();
        }
    }

    public String getCreatedAtLabel() {
        return createdAt == null ? "" : createdAt.format(DATE_TIME_FORMATTER);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TeamRequest getTeamRequest() {
        return teamRequest;
    }

    public void setTeamRequest(TeamRequest teamRequest) {
        this.teamRequest = teamRequest;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelegram() {
        return telegram;
    }

    public void setTelegram(String telegram) {
        this.telegram = telegram;
    }

    public String getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(String experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    public String getPortfolioUrl() {
        return portfolioUrl;
    }

    public void setPortfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
    }

    public String getMotivation() {
        return motivation;
    }

    public void setMotivation(String motivation) {
        this.motivation = motivation;
    }

    public String getSkillScores() {
        return skillScores;
    }

    public void setSkillScores(String skillScores) {
        this.skillScores = skillScores;
    }

    public Integer getWeightedSkillScore() {
        return weightedSkillScore;
    }

    public void setWeightedSkillScore(Integer weightedSkillScore) {
        this.weightedSkillScore = weightedSkillScore;
    }

    public Boolean getPassedSkillFilter() {
        return passedSkillFilter;
    }

    public void setPassedSkillFilter(Boolean passedSkillFilter) {
        this.passedSkillFilter = passedSkillFilter;
    }

    public ApplicationStatus getStatus() {
        return status == null ? ApplicationStatus.PENDING : status;
    }

    public String getStatusLabel() {
        return getStatus().getLabel();
    }

    public String getStatusCssModifier() {
        return getStatus().getCssModifier();
    }

    public String getStatusPillClass() {
        return "status-pill status-pill--" + getStatusCssModifier();
    }

    public String getSkillFilterCardModifier() {
        return Boolean.TRUE.equals(passedSkillFilter) ? " application-card--passed" : " application-card--failed";
    }

    public String getSkillFilterLabel() {
        return Boolean.TRUE.equals(passedSkillFilter) ? "Прошла фильтр" : "Не прошла фильтр";
    }

    public String getSkillScoreLabel() {
        int score = weightedSkillScore == null ? 0 : weightedSkillScore;
        int passingScore = teamRequest == null ? 0 : teamRequest.getEffectiveSkillPassingScore();
        return score + " / " + passingScore;
    }

    public String getTelegramLabel() {
        return telegram == null || telegram.isBlank() ? "Telegram не указан" : telegram;
    }

    public String getMessengerContactLabel() {
        String label = teamRequest == null ? "Telegram" : teamRequest.getMessengerLabel();
        String value = telegram == null || telegram.isBlank() ? "не указан" : telegram;
        return label + ": " + value;
    }

    public String getLeadStatusUpdatePath() {
        String slug = teamRequest == null ? "" : teamRequest.getSlug();
        return "/lead/requests/" + slug + "/applications/" + id + "/status";
    }

    public boolean isDeletableByLead() {
        return getStatus() == ApplicationStatus.ACCEPTED || getStatus() == ApplicationStatus.REJECTED;
    }

    public String getLeadDeletePath() {
        String slug = teamRequest == null ? "" : teamRequest.getSlug();
        return "/lead/requests/" + slug + "/applications/" + id + "/delete";
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status == null ? ApplicationStatus.PENDING : status;
    }

    public String getTrackingToken() {
        return trackingToken;
    }

    public void setTrackingToken(String trackingToken) {
        this.trackingToken = trackingToken;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
