package ca.ulaval.glo4003.docgen.service.dto;

import ca.ulaval.glo4003.user.domain.User;

public class ActivationNotificationDto {
	private final User user;
	private final String tokenNumber;

	public ActivationNotificationDto(User user, String tokenNumber) {
		this.user = user;
		this.tokenNumber = tokenNumber;
	}

	public User getUser() {
		return user;
	}

	public String getTokenNumber() {
		return tokenNumber;
	}
}
