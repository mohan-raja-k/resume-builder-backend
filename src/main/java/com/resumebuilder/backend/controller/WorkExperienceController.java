package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.WorkExperienceModel;
import com.resumebuilder.backend.service.WorkExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/work_experience"})
public class WorkExperienceController {
    @Autowired
    WorkExperienceService wes;

    @PostMapping({"/create"})
    public WorkExperienceModel create(@RequestBody WorkExperienceModel wem) {
        return wes.save(wem);
    }

    @GetMapping({"/all"})
    public List<WorkExperienceModel> getAll() {
        return wes.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public List<WorkExperienceModel> getByUserId(@PathVariable Long userId) {
        return wes.findByUserId(userId);
    }
}