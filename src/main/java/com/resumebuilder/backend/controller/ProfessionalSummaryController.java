package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.ProfessionalSummaryModel;
import com.resumebuilder.backend.service.ProfessionalSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/professional_summary"})
public class ProfessionalSummaryController {
    @Autowired
    ProfessionalSummaryService pss;

    @PostMapping({"/create"})
    public ProfessionalSummaryModel create(@RequestBody ProfessionalSummaryModel psm) {
        return pss.save(psm);
    }

    @GetMapping({"/all"})
    public List<ProfessionalSummaryModel> getAll() {
        return pss.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public ProfessionalSummaryModel getByUserId(@PathVariable Long userId) {
        return pss.findByUserId(userId);
    }
}