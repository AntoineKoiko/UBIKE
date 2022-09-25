package ca.ulaval.glo4003.exception.service;

public interface ErrorExceptionMapperService {
	HandledExceptionDto mapToHandledException(Exception exception);

	boolean isSupported(Exception exception);
}
