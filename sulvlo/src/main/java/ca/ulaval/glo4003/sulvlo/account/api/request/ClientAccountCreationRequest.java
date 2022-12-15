package ca.ulaval.glo4003.sulvlo.account.api.request;


import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ClientAccountCreationRequest {
    @NotBlank
    private String lastName;
    @NotBlank
    private String firstName;
    @NotNull
    private LocalDate birthDate;
    @NotNull
    private Gender gender;
    @NotBlank
    private String iDUL;
    @Email
    private String email;
    @NotBlank
    private String password;

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getiDUL() {
        return iDUL;
    }

    public void setiDUL(String iDUL) {
        this.iDUL = iDUL;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
