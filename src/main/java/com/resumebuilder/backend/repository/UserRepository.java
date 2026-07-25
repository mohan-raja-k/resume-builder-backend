package com.resumebuilder.backend.repository;

import com.resumebuilder.backend.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<UserModel,Long> {

    @Query("select u from UserModel u where u.email=:email")
    UserModel findByEmail(String email);
}
