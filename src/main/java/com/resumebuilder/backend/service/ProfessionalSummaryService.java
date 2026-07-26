package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.ProfessionalSummaryModel;
import com.resumebuilder.backend.repository.ProfessionalSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessionalSummaryService {
    @Autowired
    ProfessionalSummaryRepository psr;
    public ProfessionalSummaryModel save(ProfessionalSummaryModel psm)
    {
        return psr.save(psm);
    }
    public List<ProfessionalSummaryModel> findAll()
    {
        return psr.findAll();
    }
    public ProfessionalSummaryModel findByUserId(Long userId) {
        return psr.findByUser_Id(userId);
    }

}
