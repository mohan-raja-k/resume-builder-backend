package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.EducationModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<EducationModel,Long> {
    List<EducationModel> findByUser_Id(Long userId);
}
