package com.teamwidget.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.teamwidget.model.CandidateApplication;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.repository.CandidateApplicationRepository;
import com.teamwidget.web.ApplicationForm;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CandidateApplicationServiceTest {

    @Mock
    private CandidateApplicationRepository candidateApplicationRepository;

    @InjectMocks
    private CandidateApplicationService candidateApplicationService;

    @Test
    void createApplicationCalculatesWeightedScoreAndPassingFilter() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSkillRequirements("Java:2, Spring Boot:1");
        teamRequest.setSkillPassingScore(20);
        teamRequest.setExperienceLevelEnabled(true);

        ApplicationForm applicationForm = new ApplicationForm();
        applicationForm.setFullName("Иван Иванов");
        applicationForm.setEmail("ivan@example.com");
        applicationForm.setExperienceLevel("Middle");
        applicationForm.setMotivation("Могу быстро включиться в работу и закрывать бэкенд-задачи.");
        applicationForm.setSkillNames(List.of("Java", "Spring Boot"));
        applicationForm.setSkillRatings(List.of(8, 6));

        when(candidateApplicationRepository.save(any(CandidateApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CandidateApplication application = candidateApplicationService.createApplication(teamRequest, applicationForm);

        assertThat(application.getWeightedSkillScore()).isEqualTo(22);
        assertThat(application.getPassedSkillFilter()).isTrue();
        assertThat(application.getSkillScores()).isEqualTo("Java: 8/10 x2; Spring Boot: 6/10 x1");
        assertThat(application.getExperienceLevel()).isEqualTo("Middle");
    }

    @Test
    void createApplicationClampsRatingAndUsesDefaultExperienceWhenFieldDisabled() {
        TeamRequest teamRequest = new TeamRequest();
        teamRequest.setSkillRequirements("Java:3");
        teamRequest.setSkillPassingScore(25);
        teamRequest.setExperienceLevelEnabled(false);

        ApplicationForm applicationForm = new ApplicationForm();
        applicationForm.setFullName("Иван Иванов");
        applicationForm.setEmail("ivan@example.com");
        applicationForm.setMotivation("Есть релевантный опыт в Java и желание быстро приносить пользу команде.");
        applicationForm.setSkillNames(List.of("Java"));
        applicationForm.setSkillRatings(List.of(15));

        when(candidateApplicationRepository.save(any(CandidateApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CandidateApplication application = candidateApplicationService.createApplication(teamRequest, applicationForm);

        assertThat(application.getWeightedSkillScore()).isEqualTo(30);
        assertThat(application.getPassedSkillFilter()).isTrue();
        assertThat(application.getSkillScores()).isEqualTo("Java: 10/10 x3");
        assertThat(application.getExperienceLevel()).isEqualTo("Не указано");
    }
}
