package ca.ulaval.glo4003.common.domain.exception;

public abstract class ErrorException extends Exception {
	private final ErrorType errorType;
	private final String description;

	protected ErrorException(ErrorType errorType, String description) {
		this.errorType = errorType;
		this.description = description;
	}

	@Override
	public String getMessage() {
		return String.format("%s -- %s", super.getMessage(), getDescription());
	}

	public ErrorType getErrorType() {
		return errorType;
	}

	public String getDescription() {
		return description;
	}
}
