package ca.ulaval.glo4003.exception.api.response;

public class ErrorExceptionResponse {
	private String code;
	private String description;

	public ErrorExceptionResponse() {
	}

	public ErrorExceptionResponse(String code, String description) {
		this.code = code;
		this.description = description;
	}

	public String getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	}
}
