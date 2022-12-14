package ca.ulaval.glo4003.sulvlo.account.domain.identification;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class Identification {

    private static final Pattern nameValidator = Pattern.compile("^[a-z, .'-]+$", Pattern.CASE_INSENSITIVE);
    private final String firstName;
    private final String lastName;
    private final Gender gender;
    private final ContactInfo contactInfo;
    private final Idul idul;
    private final Role role;
    private final LocalDate birthDate;

    public Identification(String firstName, String lastName, LocalDate birthDate, Gender gender,
                          Idul idul, ContactInfo contactInfo, Role role) {
        validateFirstName(firstName);
        validateLastName(lastName);
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.contactInfo = contactInfo;
        this.birthDate = birthDate;
        this.idul = idul;
        this.role = role;
    }

    private void validateFirstName(String firstName) {
        if (!nameValidator.matcher(firstName).matches()) {
            throw new AccountException(
                    String.format("Invalid firstName use this format %s", nameValidator.pattern()));
        }
    }

    private void validateLastName(String lastName) {
        if (!nameValidator.matcher(lastName).matches()) {
            throw new AccountException(
                    String.format("Invalid lastName use this format %s", nameValidator.pattern()));
        }
    }

    public boolean compare(Identification otherIdentification) {
        return otherIdentification.idul.equals(idul) &&
                otherIdentification.contactInfo.email().equals(contactInfo.email());
    }

    public Idul getIdul() {
        return idul;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public Role getRole() {
        return role;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int computeAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
