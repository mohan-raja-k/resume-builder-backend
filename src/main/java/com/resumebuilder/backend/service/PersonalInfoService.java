package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.PersonalInfoModel;
import com.resumebuilder.backend.repository.PersonalInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonalInfoService {
    @Autowired
    PersonalInfoRepository pir;

    public PersonalInfoModel save(PersonalInfoModel pim)
    {

        return pir.save(pim);
    }
    public List<PersonalInfoModel> findAll()
    {
        return pir.findAll();
    }

    public PersonalInfoModel findByUserId(Long userId) {
        return pir.findByUser_Id(userId);
    }
}
