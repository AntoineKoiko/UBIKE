package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ActivationNotificationGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

@Component(uniqueName = "activationDistributionService")
public class ActivationDistributionService {
	private final ActivationNotificationGenerationService activationNotificationGenerationService;
	private final DistributorComposite distributorComposite;

	public ActivationDistributionService(
			@Autowired(uniqueName = "activationNotificationGenerationService") ActivationNotificationGenerationService activationNotificationGenerationService,
			@Autowired(uniqueName = "distributorComposite") DistributorComposite distributorComposite) {
		this.activationNotificationGenerationService = activationNotificationGenerationService;
		this.distributorComposite = distributorComposite;
	}

	public void distributeActivation(User user, Activation activation) {
		Document document = activationNotificationGenerationService.generateActivationNotification(
				new ActivationNotificationDto(user, activation.tokenNumber()));
		distributorComposite.distribute(document, user);
	}
}
