package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.SkillModel;
import com.resumebuilder.backend.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/skill"})
public class SkillController {
    @Autowired
    SkillService ss;

    @PostMapping({"/create"})
    public SkillModel create(@RequestBody SkillModel sm) {
        return ss.save(sm);
    }

    @GetMapping({"/all"})
    public List<SkillModel> getAll() {
        return ss.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public List<SkillModel> getByUserId(@PathVariable Long userId) {
        return ss.findByUserId(userId);
    }
}