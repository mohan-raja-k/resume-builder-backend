package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.CertificationModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificationsRepository extends JpaRepository<CertificationModel,Long> {
    List<CertificationModel> findByUser_Id(Long userId);
}
