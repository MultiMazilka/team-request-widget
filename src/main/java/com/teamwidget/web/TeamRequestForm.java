package com.teamwidget.web;

import com.teamwidget.model.RequestStatus;
import com.teamwidget.model.RequestPlacement;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TeamRequestForm {

    @NotBlank(message = "Укажите название продукта.")
    @Size(max = 160, message = "Название продукта слишком длинное.")
    private String productName;

    @NotBlank(message = "Нужен короткий подзаголовок продукта.")
    @Size(max = 220, message = "Подзаголовок слишком длинный.")
    private String productTagline;

    @NotBlank(message = "Укажите название команды.")
    @Size(max = 160, message = "Название команды слишком длинное.")
    private String teamName;

    @NotBlank(message = "Укажите заголовок запроса.")
    @Size(max = 220, message = "Заголовок запроса слишком длинный.")
    private String requestTitle;

    @NotBlank(message = "Нужно краткое описание запроса.")
    @Size(max = 400, message = "Краткое описание слишком длинное.")
    private String requestSummary;

    @NotBlank(message = "Опишите продукт.")
    private String productDescription;

    @NotBlank(message = "Опишите задачу для кандидата.")
    private String requestDetails;

    @NotBlank(message = "Укажите стек через запятую.")
    @Size(max = 400, message = "Стек слишком длинный.")
    private String technologyStack;

    @NotBlank(message = "Укажите стек и вес для фильтра.")
    @Size(max = 600, message = "Список стеков слишком длинный.")
    private String skillRequirements;

    @NotNull(message = "Укажите проходной балл.")
    @Min(value = 1, message = "Проходной балл должен быть больше 0.")
    @Max(value = 1000, message = "Проходной балл слишком высокий.")
    private Integer skillPassingScore;

    @NotBlank(message = "Укажите стадию продукта.")
    @Size(max = 120, message = "Стадия продукта слишком длинная.")
    private String productStage;

    @NotBlank(message = "Укажите формат вовлечения.")
    @Size(max = 120, message = "Формат вовлечения слишком длинный.")
    private String commitmentLabel;

    @NotNull(message = "Укажите число мест.")
    @Min(value = 1, message = "Должно быть хотя бы одно место.")
    private Integer requestedSlots;

    @NotNull(message = "Выберите статус.")
    private RequestStatus status;

    @NotNull(message = "Выберите формат размещения.")
    private RequestPlacement placement;

    @NotBlank(message = "Укажите подпись кнопки.")
    @Size(max = 120, message = "Подпись кнопки слишком длинная.")
    private String buttonLabel;

    @NotBlank(message = "Укажите название поля мессенджера.")
    @Size(max = 80, message = "Название мессенджера слишком длинное.")
    private String messengerLabel;

    @NotBlank(message = "Укажите подсказку для поля портфолио.")
    @Size(max = 180, message = "Подсказка для портфолио слишком длинная.")
    private String portfolioPlaceholder;

    private Boolean experienceLevelEnabled = true;

    @Size(max = 600, message = "Список вариантов опыта слишком длинный.")
    private String experienceLevelOptions;

    private Boolean statusRecoveryByEmailEnabled = true;

    public boolean isEmpty() {
        return productName == null && requestTitle == null;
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

    public Boolean getExperienceLevelEnabled() {
        return experienceLevelEnabled;
    }

    public void setExperienceLevelEnabled(Boolean experienceLevelEnabled) {
        this.experienceLevelEnabled = experienceLevelEnabled;
    }

    public String getExperienceLevelOptions() {
        return experienceLevelOptions;
    }

    public void setExperienceLevelOptions(String experienceLevelOptions) {
        this.experienceLevelOptions = experienceLevelOptions;
    }

    public Boolean getStatusRecoveryByEmailEnabled() {
        return statusRecoveryByEmailEnabled;
    }

    public void setStatusRecoveryByEmailEnabled(Boolean statusRecoveryByEmailEnabled) {
        this.statusRecoveryByEmailEnabled = statusRecoveryByEmailEnabled;
    }
}
