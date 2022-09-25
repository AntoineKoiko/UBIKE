package ca.ulaval.glo4003.exception.service;

public class HandledExceptionDto {
	private final int status;
	private final Exception exception;

	public HandledExceptionDto(int status, Exception exception) {
		this.status = status;
		this.exception = exception;
	}

	public int getStatus() {
		return status;
	}

	public Exception getException() {
		return exception;
	}
}
