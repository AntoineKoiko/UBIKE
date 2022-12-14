package ca.ulaval.glo4003.sulvlo.app.exception;

import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.exception.service.HandledExceptionDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class ErrorExceptionMapperServiceComposite implements ErrorExceptionMapperService {
	private static final Logger LOGGER = LoggerFactory.getLogger(ErrorExceptionMapperServiceComposite.class);
	private final List<ErrorExceptionMapperService> errorExceptionMapperServices;

	public ErrorExceptionMapperServiceComposite(List<ErrorExceptionMapperService> errorExceptionMapperServices) {
		this.errorExceptionMapperServices = errorExceptionMapperServices;
	}

	@Override
	public HandledExceptionDto mapToHandledException(Exception errorException) {
		List<ErrorExceptionMapperService> supportingServices = errorExceptionMapperServices.stream()
				.filter(errorExceptionMapperService -> errorExceptionMapperService.isSupported(errorException))
				.toList();
		if (supportingServices.size() > 1) {
			LOGGER.warn("Many mapper services found for {}", errorException.getClass());
		}
		return supportingServices.stream().findFirst()
				.map(service -> service.mapToHandledException(errorException)).orElseThrow(() -> {
					errorException.printStackTrace();
					return new RuntimeException("Error is not mapped");
				});
	}

	@Override
	public boolean isSupported(Exception exception) {
		return errorExceptionMapperServices.stream()
				.anyMatch(errorExceptionMapperService -> errorExceptionMapperService.isSupported(exception));
	}
}
