package com.teamwidget.model;

public enum ApplicationStatus {
    PENDING("На рассмотрении", "pending"),
    ACCEPTED("Принята", "accepted"),
    REJECTED("Отклонена", "rejected");

    private final String label;
    private final String cssModifier;

    ApplicationStatus(String label, String cssModifier) {
        this.label = label;
        this.cssModifier = cssModifier;
    }

    public String getLabel() {
        return label;
    }

    public String getCssModifier() {
        return cssModifier;
    }
}
