package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.EducationModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationRepository extends JpaRepository<EducationModel,Long> {
}
