package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "activationNotificationFactory")
public class ActivationNotificationFactory {
	public ActivationNotification createActivationNotification(ActivationNotificationDto activationNotificationDto) {
		return new ActivationNotification(activationNotificationDto.getUser(),
				activationNotificationDto.getTokenNumber());
	}
}
