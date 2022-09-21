package ca.ulaval.glo4003.common.domain.exception;

public class InvalidParameterErrorException extends ErrorException {
	public InvalidParameterErrorException(String description) {
		super(ErrorType.INVALID_PARAMETER, description);
	}
}
