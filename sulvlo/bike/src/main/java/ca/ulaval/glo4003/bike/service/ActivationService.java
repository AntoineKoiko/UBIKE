package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.bike.domain.bike.activation.ActivationFactory;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.security.InvalidParameterException;

@Component(uniqueName = "activationService")
public class ActivationService {
	private final TokenRepository<Activation> activationRepository;
	private final ActivationDistributionService activationDistributionService;
	private final ActivationFactory activationFactory;
	private final UserService userService;
	private final PassService passService;

	public ActivationService(
			@Autowired(uniqueName = "activationRepository") TokenRepository<Activation> activationRepository,
			@Autowired(uniqueName = "activationDistributionService") ActivationDistributionService activationDistributionService,
			@Autowired(uniqueName = "activationFactory") ActivationFactory activationFactory,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "passService") PassService passService) {
		this.activationRepository = activationRepository;
		this.activationDistributionService = activationDistributionService;
		this.activationFactory = activationFactory;
		this.userService = userService;
		this.passService = passService;
	}

	public void authorizeTravels(Idul idul) {
		User user = userService.findUserByIdul(idul);
		passService.validatePass(user);
		Activation activation = activationFactory.createActivation(user);
		activationRepository.save(activation);
		activationDistributionService.distributeActivation(user, activation);
	}

	public void revokeActivation(String token, String userId) {
		Activation activation = activationRepository.findByTokenNumberWithHolderNumber(token, userId);

		if (activation == null || activation.isExpired()) {
			throw new InvalidParameterException("Activation code is not valid");
		}
		activation.revoke();
	}
}
