package ca.ulaval.glo4003.sulvlo.account.domain.identification;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Objects;

import java.util.regex.Pattern;

public class Idul {
	private static final Pattern iDULValidator = Pattern.compile("[a-zA-Z]{5}\\d{0,3}");
	private final String value;

	@JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
	public Idul(@JsonProperty("value") String value) throws AccountException {
		if (!isValidIdul(value)) {
			throw new AccountException(
					String.format("Invalid IDUL use this format %s", iDULValidator.pattern()));
		}
		this.value = value;
	}

	public static boolean isValidIdul(String value) {
		return iDULValidator.matcher(value).matches();
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(value);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Idul idul = (Idul) o;
		return Objects.equal(value, idul.value);
	}

	public String getValue() {
		return value;
	}
}
