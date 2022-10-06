package ca.ulaval.glo4003.docgen.service;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.activationAcc.ActivationAccNotification;
import ca.ulaval.glo4003.docgen.domain.activationAcc.ActivationAccNotificationFactory;
import ca.ulaval.glo4003.docgen.domain.activationAcc.ActivationAccNotificationWrapperFactory;
import ca.ulaval.glo4003.docgen.service.dto.ActivationAccNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "activationAccNotificationGenerationService")
public class ActivationAccNotificationGenerationService {
	private final ActivationAccNotificationWrapperFactory activationAccNotificationWrapperFactory;
	private final ActivationAccNotificationFactory activationAccNotificationFactory;

	public ActivationAccNotificationGenerationService(
			@Autowired(uniqueName = "activationAccNotificationWrapperFactory") ActivationAccNotificationWrapperFactory activationAccNotificationWrapperFactory,
			@Autowired(uniqueName = "activationAccNotificationFactory") ActivationAccNotificationFactory activationAccNotificationFactory) {
		this.activationAccNotificationWrapperFactory = activationAccNotificationWrapperFactory;
		this.activationAccNotificationFactory = activationAccNotificationFactory;
	}

	public Document generateActivationAccNotification(ActivationAccNotificationDto activationAccNotificationDto) {
		ActivationAccNotification activationAccNotification =
				activationAccNotificationFactory.createActivationAccNotification(activationAccNotificationDto);
		return activationAccNotificationWrapperFactory.wrapActivationAccNotification(activationAccNotification);
	}

}
