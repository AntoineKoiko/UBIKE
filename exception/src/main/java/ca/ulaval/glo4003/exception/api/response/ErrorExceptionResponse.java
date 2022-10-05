package ca.ulaval.glo4003.exception.api.response;

public class ErrorExceptionResponse {
	private String description;

	private String exceptionName;

	public ErrorExceptionResponse() {
	}

	public ErrorExceptionResponse(String description, String exceptionName) {
		this.description = description;
		this.exceptionName = exceptionName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getExceptionName() {
		return exceptionName;
	}

	public void setExceptionName(String exceptionName) {
		this.exceptionName = exceptionName;
	}
}
