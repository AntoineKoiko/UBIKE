package ca.ulaval.glo4003.app.api;

import ca.ulaval.glo4003.common.domain.exception.AppContextErrorException;
import ca.ulaval.glo4003.common.domain.exception.ErrorException;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ErrorExceptionMapper implements ExceptionMapper<ErrorException> {
	private ErrorExceptionAssembler errorExceptionAssembler;

	@Inject
	public ErrorExceptionMapper(ErrorExceptionAssembler errorExceptionAssembler) throws AppContextErrorException {
		this.errorExceptionAssembler = errorExceptionAssembler;
		ErrorCodeStatus.validateAllExceptionsAreMapped();
	}

	@Override
	public Response toResponse(ErrorException errorException) {
		return Response.status(ErrorCodeStatus.mapToErrorStatus(errorException.getErrorType()).getStatusCode())
				.type(MediaType.APPLICATION_JSON)
				.entity(errorExceptionAssembler.toDto(errorException))
				.build();
	}
}
