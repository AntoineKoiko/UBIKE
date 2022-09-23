package ca.ulaval.glo4003.exception.domain;

public class InvalidParameterErrorException extends ErrorException {
	public InvalidParameterErrorException(String description) {
		super(ErrorType.INVALID_PARAMETER, description);
	}
}
