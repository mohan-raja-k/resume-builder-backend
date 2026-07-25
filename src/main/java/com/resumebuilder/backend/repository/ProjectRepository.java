package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectModel,Long> {
}
