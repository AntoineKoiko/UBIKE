package ca.ulaval.glo4003.exception.api;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.exception.domain.ErrorException;
import ca.ulaval.glo4003.injection.domain.annotation.Component;

@Component(uniqueName = "errorExceptionAssembler")
public class ErrorExceptionAssembler {

	public ErrorExceptionResponse toDto(ErrorException errorException) {
		return new ErrorExceptionResponse(errorException.getErrorType().name(), errorException.getDescription());
	}
}
