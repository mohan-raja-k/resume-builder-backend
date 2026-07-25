package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "education")
public class EducationModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private UserModel user;
    @Column(nullable = false)
    private String institutionName;
    @Column(nullable = false)
    private String degree;
    @Column(nullable = false)
    private String field;
    @Column(nullable = false)
    private LocalDate startYear;
    @Column(nullable = true)
    private LocalDate endYear;
    @Column(nullable = true)
    private String grade;
}
