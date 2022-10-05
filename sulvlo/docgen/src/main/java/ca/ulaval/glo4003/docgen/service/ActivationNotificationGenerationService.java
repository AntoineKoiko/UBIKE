package ca.ulaval.glo4003.docgen.service;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.activation.ActivationNotification;
import ca.ulaval.glo4003.docgen.domain.activation.ActivationNotificationFactory;
import ca.ulaval.glo4003.docgen.domain.activation.ActivationNotificationWrapperFactory;
import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "activationNotificationGenerationService")
public class ActivationNotificationGenerationService {
	private final ActivationNotificationWrapperFactory activationNotificationWrapperFactory;
	private final ActivationNotificationFactory activationNotificationFactory;

	public ActivationNotificationGenerationService(
			@Autowired(uniqueName = "activationNotificationWrapperFactory") ActivationNotificationWrapperFactory activationNotificationWrapperFactory,
			@Autowired(uniqueName = "activationNotificationFactory") ActivationNotificationFactory activationNotificationFactory) {
		this.activationNotificationWrapperFactory = activationNotificationWrapperFactory;
		this.activationNotificationFactory = activationNotificationFactory;
	}

	public Document generateActivationNotification(ActivationNotificationDto activationNotificationDto) {
		ActivationNotification activationNotification =
				activationNotificationFactory.createActivationNotification(activationNotificationDto);
		return activationNotificationWrapperFactory.wrapActivationNotification(activationNotification);
	}
}
