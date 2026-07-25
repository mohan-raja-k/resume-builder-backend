package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "project")
public class ProjectModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private UserModel user;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false,length = 2000)
    private String description;
    @Column(nullable = false)
    private String techStack;
    @Column(nullable = true)
    private String projectLink;

}
