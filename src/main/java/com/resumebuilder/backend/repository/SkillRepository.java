package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.SkillModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<SkillModel,Long> {
}
