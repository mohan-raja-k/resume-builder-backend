package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "certification")

public class CertificationModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private UserModel user;
    @Column(nullable = false)
    private String certificationName;
    @Column(nullable = true)
    private String issuedBy;
    @Column(nullable = true)
    private LocalDate year;
}
