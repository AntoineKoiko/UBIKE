package ca.ulaval.glo4003.user.domain;

import java.security.InvalidParameterException;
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
	private LocalDate birthDate;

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
			throw new InvalidParameterException(
					String.format("Invalid firstName use this format %s", nameValidator.pattern()));
		}
	}

	private void validateLastName(String lastName) {
		if (!nameValidator.matcher(lastName).matches()) {
			throw new InvalidParameterException(
					String.format("Invalid lastName use this format %s", nameValidator.pattern()));
		}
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

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public Idul getIDUL() {
		return idul;
	}

	public int computeAge() {
		return Period.between(birthDate, LocalDate.now()).getYears();
	}

	public ContactInfo getContactInfo() {
		return contactInfo;
	}

	public Role getRole() {
		return role;
	}
}
