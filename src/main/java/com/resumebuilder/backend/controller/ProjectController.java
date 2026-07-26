package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.ProjectModel;
import com.resumebuilder.backend.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/project"})
public class ProjectController {
    @Autowired
    ProjectService ps;

    @PostMapping({"/create"})
    public ProjectModel create(@RequestBody ProjectModel pm) {
        return ps.save(pm);
    }

    @GetMapping({"/all"})
    public List<ProjectModel> getAll() {
        return ps.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public List<ProjectModel> getByUserId(@PathVariable Long userId) {
        return ps.findByUserId(userId);
    }
}