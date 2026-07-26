package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.ProjectModel;
import com.resumebuilder.backend.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    @Autowired
    ProjectRepository ptr;

    public ProjectModel save(ProjectModel ptm)
    {

        return ptr.save(ptm);
    }

    public List<ProjectModel> findAll()
    {
        return ptr.findAll();
    }
    public List<ProjectModel> findByUserId(Long userId) {
        return ptr.findByUser_Id(userId);
    }
}
