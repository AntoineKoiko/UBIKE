package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.activation.Activation;
import ca.ulaval.glo4003.bike.domain.activation.ActivationFactory;
import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ActivationNotificationGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.passe.service.PassService;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

@Component(uniqueName = "activationService")
public class ActivationService {
	private final TokenRepository<Activation> activationRepository;
	private final ActivationNotificationGenerationService activationNotificationGenerationService;
	private final DistributorComposite distributorComposite;
	private final ActivationFactory activationFactory;
	private final UserService userService;
	private final PassService passService;

	public ActivationService(
			@Autowired(uniqueName = "activationRepository") TokenRepository<Activation> activationRepository,
			@Autowired(uniqueName = "activationNotificationGenerationService") ActivationNotificationGenerationService activationNotificationGenerationService,
			@Autowired(uniqueName = "distributorComposite") DistributorComposite distributorComposite,
			@Autowired(uniqueName = "activationFactory") ActivationFactory activationFactory,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "passService") PassService passService) {
		this.activationRepository = activationRepository;
		this.activationNotificationGenerationService = activationNotificationGenerationService;
		this.distributorComposite = distributorComposite;
		this.activationFactory = activationFactory;
		this.userService = userService;
		this.passService = passService;
	}

	public void authorizeTravels(Idul idul) {
		User user = userService.findUserByIdul(idul);
		passService.validatePass(user);
		Activation activation = activationFactory.createActivation(user);
		activationRepository.save(activation);
		Document document = activationNotificationGenerationService.generateActivationNotification(
				new ActivationNotificationDto(user, activation.tokenNumber()));
		distributorComposite.distribute(document, user);
	}
}
