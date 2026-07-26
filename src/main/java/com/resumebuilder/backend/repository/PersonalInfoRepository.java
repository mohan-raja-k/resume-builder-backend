package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.PersonalInfoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonalInfoRepository extends JpaRepository<PersonalInfoModel,Long> {
    PersonalInfoModel findByUser_Id(Long userId);

}
