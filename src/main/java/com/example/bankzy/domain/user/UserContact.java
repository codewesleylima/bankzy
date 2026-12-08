package com.example.bankzy.domain.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class UserContact {

    private String userPhoneNumber;
    private String userEmail;

    protected UserContact() {

    }

    public UserContact(String userPhoneNumber, String userEmail){
        this.userPhoneNumber = userPhoneNumber;
        this.userEmail = userEmail;
    }
}
