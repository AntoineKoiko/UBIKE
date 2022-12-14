package ca.ulaval.glo4003.sulvlo.account.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.validator.routines.EmailValidator;

import java.security.InvalidParameterException;


public class Email {
    private static final EmailValidator emailValidator = EmailValidator.getInstance();
    private final String emailString;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Email(@JsonProperty("emailString") String emailString) throws InvalidParameterException {
        if (!emailValidator.isValid(emailString)) {
            throw new AccountException("invalid email format, use '{domain@host}'");
        }
        this.emailString = emailString;
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(emailString).toHashCode();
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
    public String toString() {
        return emailString;
    }
}
