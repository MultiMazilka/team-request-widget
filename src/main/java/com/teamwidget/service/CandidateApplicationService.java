package com.teamwidget.service;

import com.teamwidget.model.CandidateApplication;
import com.teamwidget.model.ApplicationStatus;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.repository.CandidateApplicationRepository;
import com.teamwidget.web.ApplicationForm;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CandidateApplicationService {

    private final CandidateApplicationRepository candidateApplicationRepository;

    public CandidateApplicationService(CandidateApplicationRepository candidateApplicationRepository) {
        this.candidateApplicationRepository = candidateApplicationRepository;
    }

    public CandidateApplication createApplication(TeamRequest teamRequest, ApplicationForm applicationForm) {
        SkillScoreResult skillScoreResult = calculateSkillScore(teamRequest, applicationForm);

        CandidateApplication application = new CandidateApplication();
        application.setTeamRequest(teamRequest);
        application.setFullName(applicationForm.getFullName());
        application.setEmail(applicationForm.getEmail());
        application.setTelegram(applicationForm.getTelegram());
        application.setExperienceLevel(teamRequest.isExperienceLevelEnabled() ? applicationForm.getExperienceLevel() : "Не указано");
        application.setPortfolioUrl(applicationForm.getPortfolioUrl());
        application.setMotivation(applicationForm.getMotivation());
        application.setSkillScores(skillScoreResult.details());
        application.setWeightedSkillScore(skillScoreResult.totalScore());
        application.setPassedSkillFilter(skillScoreResult.totalScore() >= teamRequest.getEffectiveSkillPassingScore());
        return candidateApplicationRepository.save(application);
    }

    public long countForRequest(TeamRequest teamRequest) {
        return candidateApplicationRepository.countByTeamRequest(teamRequest);
    }

    public List<CandidateApplication> findApplications(TeamRequest teamRequest) {
        return candidateApplicationRepository.findAllByTeamRequestOrderByCreatedAtDesc(teamRequest);
    }

    public CandidateApplication getByTrackingToken(TeamRequest teamRequest, String trackingToken) {
        return candidateApplicationRepository.findByTeamRequestAndTrackingToken(teamRequest, trackingToken)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
    }

    public Optional<CandidateApplication> findLatestByEmail(TeamRequest teamRequest, String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        return candidateApplicationRepository.findFirstByTeamRequestAndEmailIgnoreCaseOrderByCreatedAtDesc(teamRequest, email.trim());
    }

    public CandidateApplication updateStatus(TeamRequest teamRequest, Long applicationId, ApplicationStatus status) {
        CandidateApplication application = candidateApplicationRepository.findByIdAndTeamRequest(applicationId, teamRequest)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
        application.setStatus(status);
        return candidateApplicationRepository.save(application);
    }

    public void deleteApplication(TeamRequest teamRequest, Long applicationId) {
        CandidateApplication application = candidateApplicationRepository.findByIdAndTeamRequest(applicationId, teamRequest)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
        if (!application.isDeletableByLead()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only accepted or rejected applications can be deleted");
        }
        candidateApplicationRepository.delete(application);
    }

    private SkillScoreResult calculateSkillScore(TeamRequest teamRequest, ApplicationForm applicationForm) {
        List<String> details = new ArrayList<>();
        int totalScore = 0;

        for (TeamRequest.SkillCriterion criterion : teamRequest.getSkillCriteria()) {
            int rating = findRating(applicationForm, criterion.name());
            totalScore += rating * criterion.weight();
            details.add("%s: %d/10 x%d".formatted(criterion.name(), rating, criterion.weight()));
        }

        return new SkillScoreResult(String.join("; ", details), totalScore);
    }

    private int findRating(ApplicationForm applicationForm, String skillName) {
        List<String> skillNames = applicationForm.getSkillNames() == null ? List.of() : applicationForm.getSkillNames();
        List<Integer> skillRatings = applicationForm.getSkillRatings() == null ? List.of() : applicationForm.getSkillRatings();

        for (int index = 0; index < skillNames.size(); index++) {
            if (skillName.equals(skillNames.get(index)) && index < skillRatings.size()) {
                Integer rating = skillRatings.get(index);
                if (rating == null) {
                    return 1;
                }
                return Math.max(1, Math.min(10, rating));
            }
        }

        return 1;
    }

    private record SkillScoreResult(String details, int totalScore) {
    }
}
