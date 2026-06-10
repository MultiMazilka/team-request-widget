package com.teamwidget.web;

public record AdminWidgetRegistrationResponse(
        String slug,
        String teamName,
        String embedPagePath,
        String leadLoginUrl,
        String leadDashboardUrl,
        String widgetDataUrl,
        String scriptSnippet
) {
}
