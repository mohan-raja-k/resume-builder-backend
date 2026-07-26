package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.WorkExperienceModel;
import com.resumebuilder.backend.repository.WorkExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkExperienceService {
    @Autowired
    WorkExperienceRepository wer;

    public WorkExperienceModel save(WorkExperienceModel wem)
    {
        return wer.save(wem);
    }
    public List<WorkExperienceModel> findAll()
    {
        return wer.findAll();
    }
    public List<WorkExperienceModel> findByUserId(Long userId) {
        return wer.findByUser_Id(userId);
    }
}
