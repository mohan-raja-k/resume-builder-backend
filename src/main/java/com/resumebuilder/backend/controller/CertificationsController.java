package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.CertificationModel;
import com.resumebuilder.backend.service.CertificationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/certifications"})
public class CertificationsController {
    @Autowired
    CertificationsService cs;

    @PostMapping({"/create"})
    public CertificationModel create(@RequestBody CertificationModel cm) {
        return cs.save(cm);
    }

    @GetMapping({"/all"})
    public List<CertificationModel> getAll() {
        return cs.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public List<CertificationModel> getByUserId(@PathVariable Long userId) {
        return cs.findByUserId(userId);
    }
}

/*eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ0ZXN0QGV4YW1wbGUuY29tIiwiaWF0IjoxNzg0NzcxMjkzLCJleHAiOjE3ODQ4NTc2OTN9.O0kNLS1tIbfUoz8DV4Kk924kydejyn7NiZpXqgHCuiazC3jUEQp24W3PDVOuTrabHyqyJXkHEEfSgLtKhhG7zA*/