package ca.ulaval.glo4003.sulvlo.term.infra;

import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermValidationException;

import java.security.InvalidParameterException;
import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public class TermAssembler {
	private final Clock clock;

	public TermAssembler() {
		this(Clock.systemDefaultZone());
	}

	public TermAssembler(Clock clock) {
		this.clock = clock;
	}

	public Term toTerm(TermDto termDto) throws TermValidationException {
		return new Term(validateDate(termDto.getEnd(), "end"),
				validateDate(termDto.getStart(), "start"),
				new TermCode(termDto.getCode()), clock);
	}

	private LocalDate validateDate(String value, String fieldName) throws InvalidParameterException {
		String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);
		try {
			return LocalDate.parse(stringValidatedValue, DateTimeFormatter.ISO_LOCAL_DATE);
		} catch (DateTimeParseException e) {
			throw new InvalidParameterException(
					String.format("field '%s' is not a valid date. Update your request to ISO format.", fieldName));
		}
	}

	private String validateNotEmptyNotNullString(String value, String fieldName)
			throws InvalidParameterException {
		return Optional.ofNullable(value).filter(v -> !v.isBlank()).orElseThrow(
				() -> new InvalidParameterException(
						String.format("field '%s' is empty or null. Update your request.", fieldName)));
	}
}
