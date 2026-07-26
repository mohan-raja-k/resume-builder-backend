package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.SkillModel;
import com.resumebuilder.backend.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {
    @Autowired
    SkillRepository slr;

    public SkillModel save(SkillModel slm)
    {
        return slr.save(slm);
    }

    public List<SkillModel> findAll()
    {
        return slr.findAll();
    }
    public List<SkillModel> findByUserId(Long userId) {
        return slr.findByUser_Id(userId);
    }
}
