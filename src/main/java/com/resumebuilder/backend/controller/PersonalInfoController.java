package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.PersonalInfoModel;
import com.resumebuilder.backend.service.PersonalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/personal_info"})
public class PersonalInfoController {
    @Autowired
    PersonalInfoService pis;
    @PostMapping({"/create"})
    public PersonalInfoModel create(@RequestBody PersonalInfoModel pim)
    {
        return pis.save(pim);
    }
    @GetMapping({"/all"})
    public List<PersonalInfoModel> getAll()
    {
        return pis.findAll();
    }
    @GetMapping({"/user/{userId}"})
    public PersonalInfoModel getByUserId(@PathVariable Long userId) {
        return pis.findByUserId(userId);
    }
    }
