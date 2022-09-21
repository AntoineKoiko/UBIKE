package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.util.DateUtil;
import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class Identification {
	private static final Pattern iDULValidator = Pattern.compile("[a-zA-Z]{5}\\d{0,3}");
	private final String firstName;
	private final String lastName;
	private LocalDate birthDate;
	private final Gender gender;
	private String iDUL;

	public Identification(String firstName, String lastName, LocalDate birthDate, Gender gender, String iDUL) throws InvalidParameterErrorException {
		this.firstName = firstName;
		this.lastName = lastName;
		this.birthDate = birthDate;
		this.gender = gender;
		validateIDUL(iDUL);
		this.iDUL = iDUL;
	}

	private void validateIDUL(String iDUL) throws InvalidParameterErrorException {
		if (!iDULValidator.matcher(iDUL).matches()) {
			throw new InvalidParameterErrorException(String.format("Invalid IDUL use this format %s", iDULValidator.pattern()));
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
