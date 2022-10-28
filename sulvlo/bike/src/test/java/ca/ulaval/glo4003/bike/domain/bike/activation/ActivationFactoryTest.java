package ca.ulaval.glo4003.bike.domain.bike.activation;

import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ActivationFactoryTest {
	@InjectMocks
	private ActivationFactory activationFactory;
	private User anyUser;

	@BeforeEach
	void givenAnyUser() {
		anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	}

	@Test
	void givenUser_whenCreateActivation_thenTokenWithUser() {
		//given
		//when
		Activation token = activationFactory.createActivation(anyUser);
		//then
		Assertions.assertEquals(anyUser, token.getUser());
	}

	@Test
	void givenUser_whenCreateActivation_thenTokenWithOneMinute() {
		//given
		//when
		Activation token = activationFactory.createActivation(anyUser);
		//then
		Assertions.assertEquals(1, token.minutes());
	}

	@Test
	void givenUser_whenCreateActivation_thenActivationWithTokenNumberLessThan10Char() {
		//given
		//when
		Activation token = activationFactory.createActivation(anyUser);
		//then
		Assertions.assertTrue(token.tokenNumber().length() <= 10);
	}

	@Test
	void givenUser_whenCreateActivation_thenActivationWithTokenNumberMoreThan5Char() {
		//given
		//when
		Activation token = activationFactory.createActivation(anyUser);
		//then
		Assertions.assertTrue(token.tokenNumber().length() >= 5);
	}
}