package ca.ulaval.glo4003.exception.domain;

public class HandledException {
	private final Class<? extends Throwable> handledExceptionClazz;
	private final int status;

	public HandledException(Class<? extends Throwable> handledExceptionClazz, int status) {
		this.handledExceptionClazz = handledExceptionClazz;
		this.status = status;
	}

	public boolean isApplicableTo(Exception errorException) {
		return errorException.getClass().equals(handledExceptionClazz);
	}

	public int getStatus() {
		return status;
	}
}
