package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.EducationModel;
import com.resumebuilder.backend.repository.EducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EducationService {
    @Autowired
    EducationRepository edr;

    public EducationModel save(EducationModel edm)
    {
        return edr.save(edm);
    }
    public List<EducationModel> findAll()
    {
        return edr.findAll();

    }
    public List<EducationModel> findByUserId(Long userId) {
        return edr.findByUser_Id(userId);
    }
}
