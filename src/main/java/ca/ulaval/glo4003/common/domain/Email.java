package ca.ulaval.glo4003.common.domain;

import ca.ulaval.glo4003.common.domain.exception.InvalidParameterErrorException;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.validator.routines.EmailValidator;


public class Email {
	private static final EmailValidator emailValidator = EmailValidator.getInstance();
	private final String emailString;

	public Email(String emailString) throws InvalidParameterErrorException {
		if (!emailValidator.isValid(emailString)) {
			throw new InvalidParameterErrorException("invalid email format, use '{domain@host}'");
		}
		this.emailString = emailString;
	}

	@Override
	public String toString() {
		return emailString;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Email email = (Email) o;
		return new EqualsBuilder().append(emailString, email.emailString).isEquals();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(emailString).toHashCode();
	}
}
