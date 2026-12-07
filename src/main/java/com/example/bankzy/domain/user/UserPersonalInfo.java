package com.example.bankzy.domain.user;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Embeddable
@Getter
@Setter
public class UserPersonalInfo {

    private static final int MINIMUM_AGE = 12;
    private static final int LEGAL_MAJARITY_AGE = 18;

    private String userCpf;
    private String userRg;
    private LocalDate userBirthDate;
    private String userMotherName;
    private String userNationality;
    private Gender userGender;
    private String legalGuardianCpf;

    public boolean meetsMinimumAge() {
        if (userBirthDate == null) return false;
        return Period.between(userBirthDate, LocalDate.now()).getYears() >= MINIMUM_AGE;
    }

    public boolean isMinor() {
        if (userBirthDate == null) return false;
        int age = Period.between(userBirthDate, LocalDate.now()).getYears();
        return age >= MINIMUM_AGE && age < LEGAL_MAJARITY_AGE;
    }

    protected UserPersonalInfo(){}

    private UserPersonalInfo(String userCpf,
                             String userRg,
                             LocalDate userBirthDate,
                             String userMotherName,
                             String userNationality,
                             Gender userGender){
        this.userCpf = userCpf;
        this.userRg = userRg;
        this.userBirthDate = userBirthDate;
        this.userMotherName = userMotherName;
        this.userNationality = userNationality;
        this.userGender = userGender;

    }
}
