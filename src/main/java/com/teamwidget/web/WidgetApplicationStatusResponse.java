package com.teamwidget.web;

public record WidgetApplicationStatusResponse(
        boolean found,
        String status,
        String statusLabel,
        String candidateName,
        String createdAtLabel
) {
}
