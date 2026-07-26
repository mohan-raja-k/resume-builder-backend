package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.ProfessionalSummaryModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessionalSummaryRepository extends JpaRepository<ProfessionalSummaryModel,Long> {
    ProfessionalSummaryModel findByUser_Id(Long userId);
}
