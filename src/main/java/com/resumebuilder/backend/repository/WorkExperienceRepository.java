package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.WorkExperienceModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkExperienceRepository extends JpaRepository<WorkExperienceModel,Long> {
}
