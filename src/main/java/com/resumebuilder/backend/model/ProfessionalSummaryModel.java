package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "professional_summary")

public class ProfessionalSummaryModel {
    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private UserModel user;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 2000)
    private String description;

}
