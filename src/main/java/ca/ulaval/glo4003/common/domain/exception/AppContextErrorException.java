package ca.ulaval.glo4003.common.domain.exception;

public class AppContextErrorException extends ErrorException {
	public AppContextErrorException(String description) {
		super(ErrorType.INTERNAL_CONFIGURATION, description);
	}
}
