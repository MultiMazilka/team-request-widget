package com.teamwidget.service;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.web.ApplicationForm;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

@Service
public class ApplicationFormValidator {

    public void validateExperienceLevel(TeamRequest teamRequest, ApplicationForm applicationForm, BindingResult bindingResult) {
        if (!teamRequest.isExperienceLevelEnabled()) {
            return;
        }

        String experienceLevel = applicationForm.getExperienceLevel();
        if (experienceLevel == null || experienceLevel.isBlank()) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.required", "Выберите уровень опыта.");
            return;
        }

        if (!teamRequest.getExperienceLevelOptionList().contains(experienceLevel)) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.invalid", "Выберите вариант из списка.");
        }
    }
}
