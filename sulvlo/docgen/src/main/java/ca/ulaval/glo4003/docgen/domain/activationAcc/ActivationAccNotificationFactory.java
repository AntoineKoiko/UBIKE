package ca.ulaval.glo4003.docgen.domain.activationAcc;

import ca.ulaval.glo4003.docgen.service.dto.ActivationAccNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "activationAccNotificationFactory")
public class ActivationAccNotificationFactory {

	public ActivationAccNotification createActivationAccNotification(
			ActivationAccNotificationDto activationAccNotificationDto) {
		return new ActivationAccNotification(activationAccNotificationDto.getUser());
	}
}
