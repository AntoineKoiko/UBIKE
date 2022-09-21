package ca.ulaval.glo4003.app.api;

import ca.ulaval.glo4003.app.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.common.domain.exception.ErrorException;

public class ErrorExceptionAssembler {

	public ErrorExceptionResponse toDto(ErrorException errorException) {
		return new ErrorExceptionResponse(errorException.getErrorType().name(), errorException.getDescription());
	}
}
