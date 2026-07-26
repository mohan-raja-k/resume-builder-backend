package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.CertificationModel;
import com.resumebuilder.backend.repository.CertificationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CertificationsService {
    @Autowired
    CertificationsRepository cfr;

    public CertificationModel save(CertificationModel cfm)
    {
        return cfr.save(cfm);
    }
    public List<CertificationModel> findAll()
    {
        return cfr.findAll();
    }
    public List<CertificationModel> findByUserId(Long userId) {
        return cfr.findByUser_Id(userId);
    }
}
