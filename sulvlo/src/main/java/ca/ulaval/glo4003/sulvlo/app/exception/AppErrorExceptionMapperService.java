package ca.ulaval.glo4003.sulvlo.app.exception;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.exception.service.HandledExceptionDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import jakarta.ws.rs.NotFoundException;

import java.security.InvalidParameterException;
import java.util.List;

@Component(uniqueName = "appErrorExceptionMapperService")
public class AppErrorExceptionMapperService implements ErrorExceptionMapperService {
	private static final List<HandledException> appHandledExceptions =
			List.of(
					new HandledException(InvalidParameterException.class, 400),
					new HandledException(NotFoundException.class, 404)
			);

	@Override
	public HandledExceptionDto mapToHandledException(Exception exception) {
		return appHandledExceptions.stream()
				.filter(appHandledException -> appHandledException.isApplicableTo(exception))
				.map(appHandledException -> new HandledExceptionDto(appHandledException.getStatus(), exception))
				.findFirst().orElseThrow();
	}

	@Override
	public boolean isSupported(Exception exception) {
		return appHandledExceptions.stream()
				.anyMatch(appHandledException -> appHandledException.isApplicableTo(exception));
	}
}
