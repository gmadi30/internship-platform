package com.georgesmadi.internship_platform.company.domain.model;

import com.georgesmadi.internship_platform.company.domain.enums.CompanyClaimStatus;
import com.georgesmadi.internship_platform.company.domain.enums.CompanyStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

import java.util.UUID;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Company {

    private final CompanyId id;
    private final CompanyStatus status;
    private final CompanyClaimStatus claimStatus;
    private final CompanyInfo info;

    public static Company create(CompanyInfo information) {
        return new Company(
                CompanyId.create(),
                CompanyStatus.ACTIVE,
                CompanyClaimStatus.UNCLAIMED,
                information
        );
    }

    public static Company fromPrimitives(
            CompanyId id,
            CompanyStatus status,
            CompanyClaimStatus claimStatus,
            CompanyInfo information
    ) {
        return new Company(id, status, claimStatus, information);
    }

    public UUID getId() { return this.id.getValue(); }

    public CompanyStatus getStatus() { return this.status; }

    public CompanyClaimStatus getClaimStatus() { return this.claimStatus; }

    public String getName() { return this.info.getName().value(); }

    public String getDescription() { return this.info.getDescription().getValue(); }

    public String getWebsite() { return this.info.getWebsite().getValue(); }

    public String getStreet() { return this.info.getAddress().getStreet(); }

    public String getCity() { return this.info.getAddress().getCity(); }

    public String getPostalCode() { return this.info.getAddress().getPostalCode(); }

    public String getCountry() { return this.info.getAddress().getCountry(); }
}
