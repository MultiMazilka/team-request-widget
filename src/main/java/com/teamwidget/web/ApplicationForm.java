package com.teamwidget.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

public class ApplicationForm {

    @NotBlank(message = "Укажите имя и фамилию.")
    @Size(max = 160, message = "Имя не должно быть длиннее 160 символов.")
    private String fullName;

    @NotBlank(message = "Укажите email.")
    @Email(message = "Введите корректный email.")
    private String email;

    @Size(max = 80, message = "Контакт в мессенджере должен быть короче 80 символов.")
    private String telegram;

    @Size(max = 80, message = "Уровень опыта должен быть короче 80 символов.")
    private String experienceLevel;

    @Size(max = 300, message = "Ссылка должна быть короче 300 символов.")
    private String portfolioUrl;

    @NotBlank(message = "Расскажите, почему вы подходите команде.")
    @Size(min = 40, max = 3000, message = "Мотивация должна содержать от 40 до 3000 символов.")
    private String motivation;

    private List<String> skillNames = new ArrayList<>();

    private List<Integer> skillRatings = new ArrayList<>();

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

    public List<String> getSkillNames() {
        return skillNames;
    }

    public void setSkillNames(List<String> skillNames) {
        this.skillNames = skillNames;
    }

    public List<Integer> getSkillRatings() {
        return skillRatings;
    }

    public void setSkillRatings(List<Integer> skillRatings) {
        this.skillRatings = skillRatings;
    }
}
