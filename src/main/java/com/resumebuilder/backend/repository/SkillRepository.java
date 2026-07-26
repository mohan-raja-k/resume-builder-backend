package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.SkillModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<SkillModel,Long> {
    List<SkillModel> findByUser_Id(Long userId);
}
