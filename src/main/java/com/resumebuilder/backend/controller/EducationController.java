package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.EducationModel;
import com.resumebuilder.backend.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/education"})
public class EducationController {
    @Autowired
    EducationService es;

    @PostMapping({"/create"})
    public EducationModel create(@RequestBody EducationModel em) {
        return es.save(em);
    }

    @GetMapping({"/all"})
    public List<EducationModel> getAll() {
        return es.findAll();
    }
}