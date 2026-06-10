package com.teamwidget.repository;

import com.teamwidget.model.CandidateApplication;
import com.teamwidget.model.TeamRequest;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateApplicationRepository extends JpaRepository<CandidateApplication, Long> {

    long countByTeamRequest(TeamRequest teamRequest);

    @EntityGraph(attributePaths = "teamRequest")
    List<CandidateApplication> findAllByTeamRequestOrderByCreatedAtDesc(TeamRequest teamRequest);

    Optional<CandidateApplication> findByIdAndTeamRequest(Long id, TeamRequest teamRequest);

    Optional<CandidateApplication> findByTeamRequestAndTrackingToken(TeamRequest teamRequest, String trackingToken);

    Optional<CandidateApplication> findFirstByTeamRequestAndEmailIgnoreCaseOrderByCreatedAtDesc(TeamRequest teamRequest, String email);
}
