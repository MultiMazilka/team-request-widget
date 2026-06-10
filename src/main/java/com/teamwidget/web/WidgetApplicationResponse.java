package com.teamwidget.web;

import java.util.List;

public record WidgetApplicationResponse(
        boolean success,
        String message,
        Long applicationId,
        String trackingToken,
        String status,
        String statusLabel,
        List<String> errors
) {
}
