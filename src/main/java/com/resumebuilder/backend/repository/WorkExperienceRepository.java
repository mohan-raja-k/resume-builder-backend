package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.WorkExperienceModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperienceModel,Long> {
    List<WorkExperienceModel> findByUser_Id(Long userId);
}
