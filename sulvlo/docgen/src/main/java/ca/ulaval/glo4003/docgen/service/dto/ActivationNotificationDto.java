package ca.ulaval.glo4003.docgen.service.dto;

import ca.ulaval.glo4003.user.domain.User;

public class ActivationNotificationDto {
	private final User user;
	//TODO mettre les attributes du module de bike pour activer un velo

	public ActivationNotificationDto(User user) {
		this.user = user;
	}

	public User getUser() {
		return user;
	}
}
