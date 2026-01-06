package com.georgesmadi.internship_platform.intern.infrastructure.entity;

import com.georgesmadi.internship_platform.intern.model.InternVerificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "interns")
public class InternEntity {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false)
    private InternVerificationStatus verificationStatus;

    @Column(name = "created_at")
    private Instant createdAt;

}
