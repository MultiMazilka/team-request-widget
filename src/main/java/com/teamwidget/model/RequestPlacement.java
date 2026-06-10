package com.teamwidget.model;

public enum RequestPlacement {
    EMBEDDED("Embedded-блок", "embedded"),
    FLOATING_WIDGET("Плавающий виджет", "floating-widget");

    private final String label;
    private final String cssModifier;

    RequestPlacement(String label, String cssModifier) {
        this.label = label;
        this.cssModifier = cssModifier;
    }

    public String getLabel() {
        return label;
    }

    public String getCssModifier() {
        return cssModifier;
    }

    public boolean isEmbedded() {
        return this == EMBEDDED;
    }

    public boolean isFloatingWidget() {
        return this == FLOATING_WIDGET;
    }
}
