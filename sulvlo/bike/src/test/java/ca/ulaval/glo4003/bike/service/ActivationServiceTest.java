package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.bike.domain.bike.activation.ActivationFactory;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ActivationServiceTest {
	@Mock
	private TokenRepository<Activation> activationRepository;
	@Mock
	private ActivationDistributionService activationDistributionService;
	@Mock
	private ActivationFactory activationFactory;
	@Mock
	private UserService userService;
	@Mock
	private PassService passService;
	@InjectMocks
	private ActivationService activationService;

	@Test
	void authorizeTravels() {
		//given
		User user = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
		Activation activation = Mockito.mock(Activation.class);
		Idul idul = Mockito.mock(Idul.class);
		Mockito.when(userService.findUserByIdul(idul)).thenReturn(user);
		Mockito.when(activationFactory.createActivation(user)).thenReturn(activation);
		//when
		activationService.authorizeTravels(idul);
		//then
		Mockito.verify(passService, Mockito.times(1)).validatePass(user);
		Mockito.verify(activationRepository, Mockito.times(1)).save(activation);
		Mockito.verify(activationDistributionService,
				Mockito.times(1)).distributeActivation(user, activation);
	}
}