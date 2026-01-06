package com.georgesmadi.internship_platform.intern.model;

import com.georgesmadi.internship_platform.intern.model.exceptions.InternAlreadyVerifiedException;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Intern {

    private final InternId id;
    private final InternName name;
    private final InternEmail email;
    private final InternVerificationStatus verificationStatus;
    private final Instant createdAt;

    public static Intern create(InternName name, InternEmail email) {
        return new Intern(
                InternId.create(),
                name,
                email,
                InternVerificationStatus.UNVERIFIED,
                Instant.now()
        );
    }

    public static Intern fromPrimitives(
            InternId id,
            InternName name,
            InternEmail email,
            InternVerificationStatus verificationStatus,
            Instant createdAt
    ) {
        return new Intern(id, name, email, verificationStatus, createdAt);
    }

    public Intern verify() {
        if (this.verificationStatus == InternVerificationStatus.VERIFIED) {
            throw new InternAlreadyVerifiedException();
        }

        return new Intern(
                this.id,
                this.name,
                this.email,
                InternVerificationStatus.VERIFIED,
                this.createdAt
        );
    }

    public boolean isVerified() {
        return this.verificationStatus == InternVerificationStatus.VERIFIED;
    }

    public UUID getId() { return this.id.getValue(); }

    public String getName() { return this.name.getFirstName(); }

    public String getLastName() { return this.name.getLastName(); }

    public String getEmail() { return this.email.getValue(); }

    public InternVerificationStatus  getVerificationStatus() { return this.verificationStatus; }

    public Instant getCreatedAt() { return this.createdAt; }
}
