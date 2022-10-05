package ca.ulaval.glo4003.exception.api;

import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.exception.service.HandledExceptionDto;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class ErrorExceptionMapperResource implements ExceptionMapper<Exception> {
	private final ErrorExceptionAssembler errorExceptionAssembler;
	private final ErrorExceptionMapperService errorExceptionMapperService;

	public ErrorExceptionMapperResource(ErrorExceptionAssembler errorExceptionAssembler,
	                                    ErrorExceptionMapperService errorExceptionMapperService) {
		this.errorExceptionAssembler = errorExceptionAssembler;
		this.errorExceptionMapperService = errorExceptionMapperService;
	}

	@Override
	public Response toResponse(Exception exception) {
		HandledExceptionDto handledExceptionDto = errorExceptionMapperService.mapToHandledException(exception);
		return Response.status(handledExceptionDto.getStatus())
				.type(MediaType.APPLICATION_JSON)
				.entity(errorExceptionAssembler.toResponse(handledExceptionDto))
				.build();
	}
}
