package com.teamwidget.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdminWidgetRegistrationRequest {

    @NotBlank(message = "Укажите slug виджета.")
    @Size(max = 120, message = "Slug виджета слишком длинный.")
    private String slug;

    @NotBlank(message = "Укажите имя команды.")
    @Size(max = 160, message = "Имя команды слишком длинное.")
    private String teamName;

    @NotBlank(message = "Укажите API-ключ тимлида.")
    @Size(max = 160, message = "API-ключ тимлида слишком длинный.")
    private String leadApiKey;

    @Size(max = 220, message = "Путь страницы слишком длинный.")
    private String embedPagePath;

    @Size(max = 160, message = "Название продукта слишком длинное.")
    private String productName;

    @Size(max = 220, message = "Подзаголовок продукта слишком длинный.")
    private String productTagline;

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getLeadApiKey() {
        return leadApiKey;
    }

    public void setLeadApiKey(String leadApiKey) {
        this.leadApiKey = leadApiKey;
    }

    public String getEmbedPagePath() {
        return embedPagePath;
    }

    public void setEmbedPagePath(String embedPagePath) {
        this.embedPagePath = embedPagePath;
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
}
