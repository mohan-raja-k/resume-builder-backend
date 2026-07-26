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
    @GetMapping({"/user/{userId}"})
    public List<EducationModel> getByUserId(@PathVariable Long userId) {
        return es.findByUserId(userId);
    }
}
/*eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ0ZXN0QGcuY29tIiwiaWF0IjoxNzg1MDMyODY4LCJleHAiOjE3ODUxMTkyNjh9.cvpBzNDS70eBgHBcBGUgomKa5c3d9jlSah1dt0g1wDTGXeu2bRGs3FaN6KGxDief5o2V-eT2u1RcIc-VZ1zigg*/