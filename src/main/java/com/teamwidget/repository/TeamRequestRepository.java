package com.teamwidget.repository;

import com.teamwidget.model.TeamRequest;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRequestRepository extends JpaRepository<TeamRequest, Long> {

    Optional<TeamRequest> findBySlug(String slug);

    Optional<TeamRequest> findByEmbedPagePath(String embedPagePath);

    boolean existsBySlug(String slug);
}
