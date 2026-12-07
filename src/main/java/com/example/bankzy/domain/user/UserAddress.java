package com.example.bankzy.domain.user;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class UserAddress {

    private String userStreet;
    private String userCity;
    private String userZipCode;

    protected UserAddress() {}

    private UserAddress(String userStreet, String userCity, String userZipCode){
        this.userStreet = userStreet;
        this.userCity = userCity;
        this.userZipCode = userZipCode;
    }
}
