package ca.ulaval.glo4003.exception.api;


import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.exception.domain.ErrorType;

import java.util.Arrays;

public enum ErrorCodeStatus {
	INVALID_PARAMETER(ErrorType.INVALID_PARAMETER, 422),
	INTERNAL_CONFIGURATION(ErrorType.INTERNAL_CONFIGURATION, 503),
	UNHANDLED_USE_CASE(ErrorType.UNHANDLED_USE_CASE, 418);

	private final ErrorType errorType;
	private final int statusCode;

	ErrorCodeStatus(ErrorType errorType, int statusCode) {
		this.errorType = errorType;
		this.statusCode = statusCode;
	}

	public static void validateAllExceptionsAreMapped() throws AppContextErrorException {
		boolean allExceptionsAreMapped = Arrays.stream(ErrorCodeStatus.values())
				.allMatch(errorMapped -> Arrays.stream(ErrorType.values()).map(Enum::name).toList()
						.contains(errorMapped.name()));
		if (!allExceptionsAreMapped) {
			throw new AppContextErrorException(
					String.format("All %s must be mapped to %s", ErrorCodeStatus.class.getName(),
							ErrorType.class.getName()));
		}
	}

	public static ErrorCodeStatus mapToErrorStatus(ErrorType errorCodeName) {
		return Arrays.stream(ErrorCodeStatus.values())
				.filter(errorCodeStatus -> errorCodeStatus.errorType.equals(errorCodeName)).findFirst().orElseThrow();
	}

	public int getStatusCode() {
		return statusCode;
	}
}
