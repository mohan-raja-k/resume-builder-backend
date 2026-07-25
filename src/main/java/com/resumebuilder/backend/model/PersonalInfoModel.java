package com.resumebuilder.backend.model;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "personal_info")
public class PersonalInfoModel {
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserModel user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String email;

    private String phoneNumber;
    private String location;
    private String linkedInProfile;
    private String gitHubProfile;
}