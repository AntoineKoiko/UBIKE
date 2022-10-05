package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.activation.Activation;
import ca.ulaval.glo4003.bike.domain.activation.ActivationFactory;
import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ActivationNotificationGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

public class ActivationService {
	private final TokenRepository<Activation> activationRepository;
	private final ActivationNotificationGenerationService activationNotificationGenerationService;
	private final DistributorComposite distributorComposite;
	private final ActivationFactory activationFactory;
	private final UserService userService;

	public ActivationService(TokenRepository<Activation> activationRepository,
	                         ActivationNotificationGenerationService activationNotificationGenerationService,
	                         DistributorComposite distributorComposite, ActivationFactory activationFactory,
	                         UserService userService) {
		this.activationRepository = activationRepository;
		this.activationNotificationGenerationService = activationNotificationGenerationService;
		this.distributorComposite = distributorComposite;
		this.activationFactory = activationFactory;
		this.userService = userService;
	}

	public void authorizeTravels(String userId) {
		//TODO: Les voyages doivent être seulement possibles si la session active est celle prise dans l’abonnement
		User user = userService.findUserByIdul(userId);
		Activation activation = activationFactory.createActivation(user);
		activationRepository.save(activation);
		Document document = activationNotificationGenerationService.generateActivationNotification(
				new ActivationNotificationDto(user, activation.tokenNumber()));
		distributorComposite.distribute(document, user);
	}
}
