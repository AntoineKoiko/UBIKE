package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.util.DateUtil;
import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class Identification {
	private static final Pattern iDULValidator = Pattern.compile("[a-zA-Z]{5}\\d{0,3}");
	private static final Pattern nameValidator = Pattern.compile("^[a-z, .'-]+$", Pattern.CASE_INSENSITIVE);
	private final String firstName;
	private final String lastName;
	private final Gender gender;
	private LocalDate birthDate;
	private String iDUL;

	public Identification(String firstName, String lastName, LocalDate birthDate, Gender gender, String iDUL)
			throws InvalidParameterErrorException {
		validateFirstName(firstName);
		this.firstName = firstName;
		validateLastName(lastName);
		this.lastName = lastName;
		this.birthDate = birthDate;
		this.gender = gender;
		validateIDUL(iDUL);
		this.iDUL = iDUL;
	}

	private void validateFirstName(String firstName) throws InvalidParameterErrorException {
		if (!nameValidator.matcher(firstName).matches()) {
			throw new InvalidParameterErrorException(
					String.format("Invalid firstName use this format %s", nameValidator.pattern()));
		}
	}

	private void validateLastName(String lastName) throws InvalidParameterErrorException {
		if (!nameValidator.matcher(lastName).matches()) {
			throw new InvalidParameterErrorException(
					String.format("Invalid lastName use this format %s", nameValidator.pattern()));
		}
	}

	private void validateIDUL(String iDUL) throws InvalidParameterErrorException {
		if (!iDULValidator.matcher(iDUL).matches()) {
			throw new InvalidParameterErrorException(
					String.format("Invalid IDUL use this format %s", iDULValidator.pattern()));
		}
	}

	public String getIDUL() {
		return iDUL;
	}

	public void setIDUL(String iDUL) throws InvalidParameterErrorException {
		validateIDUL(iDUL);
		this.iDUL = iDUL;
	}

	public int computeAge() {
		return Period.between(birthDate, DateUtil.getUtcNow().toLocalDate()).getYears();
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}
}
