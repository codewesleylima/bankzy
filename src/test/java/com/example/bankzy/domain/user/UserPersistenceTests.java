package com.example.bankzy.domain.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.bankzy.controller.user.UserController;
import com.example.bankzy.repository.UserRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class UserPersistenceTests {

    @Autowired
    private UserController controller;

    @Autowired
    private UserRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void accountCreationPersistsAndRestoresUserDetails() {
        UserAddress address = new UserAddress();
        address.setUserStreet("Main Street");
        address.setUserCity("Sao Paulo");
        address.setUserZipCode("01001000");

        UserContact contact = new UserContact("11999999999", "person@example.test");
        UserPersonalInfo personal = new UserPersonalInfo();
        personal.setUserCpf("12345678909");
        personal.setUserRg("123456789");
        personal.setUserBirthDate(LocalDate.of(2000, 1, 1));
        personal.setUserMotherName("Maria");
        personal.setUserNationality("Brazilian");
        personal.setUserGender(Gender.OTHER);
        personal.setLegalGuardianCpf(null);

        UserProfessionalInfo professional = new UserProfessionalInfo();
        professional.setProfessionalInfoOccupation("Developer");
        professional.setProfessionalInfoemploymentType(EmploymentType.CLT);
        professional.setProfessionalInfoCompanyName("Example");
        professional.setProfessionalInfoCompanyCnpj("12345678000100");
        professional.setProfessionalInformallyIncome(new BigDecimal("3500.00"));
        professional.setProfessionalInfoAdmissionDate(LocalDate.of(2020, 1, 1));

        User user = new User();
        user.setUserName("Test User");
        user.setUserAddress(address);
        user.setUserContact(contact);
        user.setUserPersonalInfo(personal);
        user.setUserProfessionalInfo(professional);

        User created = controller.createNewUser(user);
        assertNotNull(created.getUserId());
        repository.flush();
        entityManager.clear();

        User loaded = repository.findById(created.getUserId()).orElseThrow();
        assertEquals("Test User", loaded.getUserName());
        assertEquals("Main Street", loaded.getUserAddress().getUserStreet());
        assertEquals("Sao Paulo", loaded.getUserAddress().getUserCity());
        assertEquals("01001000", loaded.getUserAddress().getUserZipCode());
        assertEquals("11999999999", loaded.getUserContact().getUserPhoneNumber());
        assertEquals("person@example.test", loaded.getUserContact().getUserEmail());
        assertEquals("12345678909", loaded.getUserPersonalInfo().getUserCpf());
        assertEquals("123456789", loaded.getUserPersonalInfo().getUserRg());
        assertEquals(LocalDate.of(2000, 1, 1), loaded.getUserPersonalInfo().getUserBirthDate());
        assertEquals("Maria", loaded.getUserPersonalInfo().getUserMotherName());
        assertEquals("Brazilian", loaded.getUserPersonalInfo().getUserNationality());
        assertEquals(Gender.OTHER, loaded.getUserPersonalInfo().getUserGender());
        assertEquals("Developer", loaded.getUserProfessionalInfo().getProfessionalInfoOccupation());
        assertEquals(EmploymentType.CLT, loaded.getUserProfessionalInfo().getProfessionalInfoemploymentType());
        assertEquals("Example", loaded.getUserProfessionalInfo().getProfessionalInfoCompanyName());
        assertEquals("12345678000100", loaded.getUserProfessionalInfo().getProfessionalInfoCompanyCnpj());
        assertEquals(0, new BigDecimal("3500.00").compareTo(
                loaded.getUserProfessionalInfo().getProfessionalInformallyIncome()));
        assertEquals(LocalDate.of(2020, 1, 1), loaded.getUserProfessionalInfo().getProfessionalInfoAdmissionDate());
    }

    @Test
    void minimumAgeAndMinorStatusUseDateBoundaries() {
        UserPersonalInfo personal = new UserPersonalInfo();
        assertFalse(personal.meetsMinimumAge());
        assertFalse(personal.isMinor());

        personal.setUserBirthDate(LocalDate.now().minusYears(11));
        assertFalse(personal.meetsMinimumAge());
        assertFalse(personal.isMinor());

        personal.setUserBirthDate(LocalDate.now().minusYears(12));
        assertTrue(personal.meetsMinimumAge());
        assertTrue(personal.isMinor());

        personal.setUserBirthDate(LocalDate.now().minusYears(18));
        assertTrue(personal.meetsMinimumAge());
        assertFalse(personal.isMinor());
    }
}
