package ca.ulaval.glo4003.common.domain.util;

import org.apache.commons.lang.StringUtils;

import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Optional;

public class FieldValidationUtil {

	private FieldValidationUtil() {
	}

	public static LocalDate validateDate(String value, String fieldName) throws InvalidParameterException {
		String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);
		try {
			return LocalDate.parse(stringValidatedValue, DateTimeFormatter.ISO_LOCAL_DATE);
		} catch (DateTimeParseException e) {
			throw new InvalidParameterException(
					String.format("field '%s' is not a valid date. Update your request to ISO format.", fieldName));
		}

	}

	public static String validateNotEmptyNotNullString(String value, String fieldName)
			throws InvalidParameterException {
		return Optional.ofNullable(value).filter(v -> !v.isBlank()).orElseThrow(
				() -> new InvalidParameterException(
						String.format("field '%s' is empty or null. Update your request.", fieldName)));
	}

	public static YearMonth validateYearMonth(String value, String fieldName) throws InvalidParameterException {
		String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);
		DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM/yy");
		try {
			return YearMonth.parse(stringValidatedValue, dateTimeFormatter);
		} catch (DateTimeParseException e) {
			throw new InvalidParameterException(
					String.format("field '%s' is not a valid year month. Update your request to MM/yy format.",
							fieldName));
		}
	}

	public static Boolean validateNotNullBoolean(Boolean value, String fieldName)
			throws InvalidParameterException {
		if (value == null) {
			throw new InvalidParameterException(
					String.format("field '%s' is empty or null. Update your request.", fieldName));
		}
		return value;
	}

	public static <T extends Enum<T>> Enum<T> validateEnum(String value, String fieldName, Enum<T>[] enumValues)
			throws InvalidParameterException {
		String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);
		return Arrays.stream(enumValues).filter(enumValue -> enumValue.name().equalsIgnoreCase(stringValidatedValue))
				.findFirst()
				.orElseThrow(() -> new InvalidParameterException(
						String.format("field '%s' value is not supported. Update your request with '%s'", fieldName,
								StringUtils.join(enumValues, ","))));
	}

	public static Integer validateNotNullInteger(Integer value, String fieldName) {
		return Optional.ofNullable(value).orElseThrow(
				() -> new InvalidParameterException(
						String.format("field '%s' is empty or null. Update your request.", fieldName)));
	}
}
