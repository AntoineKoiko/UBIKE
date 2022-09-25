package ca.ulaval.glo4003.exception.api;


import java.security.InvalidParameterException;
import java.util.Arrays;

public enum ErrorCodeStatus {
	INVALID_PARAMETER(InvalidParameterException.class, 422);

	private final Class<? extends Exception> errorClazz;
	private final int statusCode;

	ErrorCodeStatus(Class<? extends Exception> errorClazz, int statusCode) {
		this.errorClazz = errorClazz;
		this.statusCode = statusCode;
	}

	public static ErrorCodeStatus mapToErrorStatus(Exception e) {
		return Arrays.stream(ErrorCodeStatus.values())
				.filter(errorCodeStatus -> errorCodeStatus.errorClazz.equals(e.getClass()))
				.findFirst().orElseThrow();
	}

	public int getStatusCode() {
		return statusCode;
	}
}
