package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<ProjectModel,Long> {
    List<ProjectModel> findByUser_Id(Long userId);

}
