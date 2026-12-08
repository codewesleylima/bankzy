package com.example.bankzy.domain.user;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Embeddable
@Getter
@Setter
public class UserProfessionalInfo {

    private String professionalInfoOccupation;
    private EmploymentType professionalInfoemploymentType;
    private String professionalInfoCompanyName;
    private String professionalInfoCompanyCnpj;
    private BigDecimal professionalInformallyIncome;
    private LocalDate professionalInfoAdmissionDate;

    protected UserProfessionalInfo() {}


}
