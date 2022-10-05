package ca.ulaval.glo4003.exception.api;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.exception.service.HandledExceptionDto;

public class ErrorExceptionAssembler {

	public ErrorExceptionResponse toResponse(HandledExceptionDto handledExceptionDto) {
		return new ErrorExceptionResponse(handledExceptionDto.getException().getMessage(),
				handledExceptionDto.getException().getClass().getSimpleName());
	}
}
