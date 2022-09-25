package ca.ulaval.glo4003.exception.api;

import jakarta.inject.Inject;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ErrorExceptionMapper implements ExceptionMapper<Exception> {
	private final ErrorExceptionAssembler errorExceptionAssembler;

	@Inject
	public ErrorExceptionMapper(ErrorExceptionAssembler errorExceptionAssembler) {
		this.errorExceptionAssembler = errorExceptionAssembler;
	}

	@Override
	public Response toResponse(Exception errorException) {
		return Response.status(ErrorCodeStatus.mapToErrorStatus(errorException).getStatusCode())
				.type(MediaType.APPLICATION_JSON)
				.entity(errorExceptionAssembler.toDto(errorException))
				.build();
	}
}
