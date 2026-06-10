package com.teamwidget.web;

import java.util.List;

public record WidgetViewResponse(
        String slug,
        String teamName,
        String requestTitle,
        String requestSummary,
        String requestDetails,
        String commitmentLabel,
        Integer requestedSlots,
        String statusLabel,
        String statusModifier,
        boolean requestVisible,
        boolean acceptingApplications,
        boolean paused,
        String buttonLabel,
        String messengerLabel,
        String portfolioPlaceholder,
        boolean experienceLevelEnabled,
        List<String> experienceLevelOptions,
        boolean statusRecoveryByEmailEnabled,
        String applyUrl,
        String leadLoginUrl,
        List<String> technologyTags,
        List<WidgetSkillCriterionResponse> skillCriteria
) {
}
