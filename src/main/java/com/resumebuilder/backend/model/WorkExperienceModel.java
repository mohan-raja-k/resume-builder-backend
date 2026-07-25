package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
@Entity
@Data
@Table(name = "work_experience")
public class WorkExperienceModel {
    /*Company Name
Role
Description
Start Date
End Date (optional)*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private UserModel user;
    @Column(nullable = false)
    private String companyName;
    @Column(nullable = false)
    private String jobTitle;
    @Column(nullable = false,length = 2000)
    private String description;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = true)
    private LocalDate endDate;


}
