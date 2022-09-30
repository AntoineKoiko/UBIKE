package ca.ulaval.glo4003.passe.api.response;

import ca.ulaval.glo4003.passe.domain.PasseType;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

import java.time.LocalDate;
import java.util.UUID;

public class PasseResponse {
	private UUID id;
	private String userId;
	private String sessionCode;
	private Boolean instantBilling;
	private PasseType type;
	private Boolean isActive;
	@JsonSerialize(using = ToStringSerializer.class)
	private LocalDate validityStart;
	@JsonSerialize(using = ToStringSerializer.class)
	private LocalDate validityEnd;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSessionCode() {
		return sessionCode;
	}

	public void setSessionCode(String sessionCode) {
		this.sessionCode = sessionCode;
	}

	public Boolean getInstantBilling() {
		return instantBilling;
	}

	public void setInstantBilling(Boolean instantBilling) {
		this.instantBilling = instantBilling;
	}

	public PasseType getType() {
		return type;
	}

	public void setType(PasseType type) {
		this.type = type;
	}

	public LocalDate getValidityStart() {
		return validityStart;
	}

	public void setValidityStart(LocalDate validityStart) {
		this.validityStart = validityStart;
	}

	public LocalDate getValidityEnd() {
		return validityEnd;
	}

	public void setValidityEnd(LocalDate validityEnd) {
		this.validityEnd = validityEnd;
	}

	public Boolean getActive() {
		return isActive;
	}

	public void setActive(Boolean active) {
		isActive = active;
	}

	public static class PasseResponseBuilder {
		private PasseResponse passeResponse;

		public PasseResponseBuilder() {
			passeResponse = new PasseResponse();
		}

		public PasseResponseBuilder withId(UUID id) {
			passeResponse.setId(id);
			return this;
		}

		public PasseResponseBuilder withUserId(String userId) {
			passeResponse.setUserId(userId);
			return this;
		}

		public PasseResponseBuilder withInstantBilling(Boolean instantBilling) {
			passeResponse.setInstantBilling(instantBilling);
			return this;
		}

		public PasseResponseBuilder withType(PasseType type) {
			passeResponse.setType(type);
			return this;
		}

		public PasseResponseBuilder withValidityEnd(LocalDate validityEnd) {
			passeResponse.setValidityEnd(validityEnd);
			return this;
		}

		public PasseResponseBuilder withValidityStart(LocalDate validityStart) {
			passeResponse.setValidityStart(validityStart);
			return this;
		}

		public PasseResponseBuilder withSessionCode(String sessionCode) {
			passeResponse.setSessionCode(sessionCode);
			return this;
		}

		public PasseResponseBuilder withIsActive(Boolean isActive) {
			passeResponse.setActive(isActive);
			return this;
		}

		public PasseResponse build() {
			return this.passeResponse;
		}
	}

}
