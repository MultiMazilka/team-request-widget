package com.teamwidget.model;

public enum RequestStatus {
    OPEN("\u0412\u0435\u0434\u0451\u0442\u0441\u044f \u043d\u0430\u0431\u043e\u0440", "open"),
    REVIEWING("\u0418\u0434\u0451\u0442 \u043e\u0442\u0431\u043e\u0440", "reviewing"),
    PAUSED("\u041d\u0430\u0431\u043e\u0440 \u043d\u0430 \u043f\u0430\u0443\u0437\u0435", "paused"),
    CLOSED("\u0417\u0430\u043a\u0440\u044b\u0442", "closed");

    private final String label;
    private final String cssModifier;

    RequestStatus(String label, String cssModifier) {
        this.label = label;
        this.cssModifier = cssModifier;
    }

    public String getLabel() {
        return label;
    }

    public String getCssModifier() {
        return cssModifier;
    }

    public boolean isRequestVisible() {
        return this != CLOSED;
    }

    public boolean isExpandable() {
        return this != CLOSED;
    }

    public boolean isPaused() {
        return this == PAUSED;
    }

    public boolean isAcceptingApplications() {
        return this == OPEN || this == REVIEWING;
    }
}
