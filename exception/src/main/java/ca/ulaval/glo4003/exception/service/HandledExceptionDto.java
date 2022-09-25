package ca.ulaval.glo4003.exception.service;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class HandledExceptionDto {
	private final int status;
	private final Exception exception;

	public HandledExceptionDto(int status, Exception exception) {
		this.status = status;
		this.exception = exception;
	}

	public int getStatus() {
		return status;
	}

	public Exception getException() {
		return exception;
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(status).append(exception).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final HandledExceptionDto that = (HandledExceptionDto) o;

		return new EqualsBuilder().append(status, that.status)
				.append(exception, that.exception).isEquals();
	}
}
