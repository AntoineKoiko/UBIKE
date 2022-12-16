package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LeaseTokenFactoryTest {
	@InjectMocks
	private LeaseTokenFactory activationFactory;

	@Test
	void whenCreateLeaseToken_thenTokenWithOneMinute() {
		//given
		//when
		Token token = activationFactory.createLeaseToken();
		//then
		Assertions.assertEquals(1, token.getMinutes());
	}

	@Test
	void whenCreateLeaseToken_thenActivationWithTokenNumberLessThan10Char() {
		//given
		//when
		Token token = activationFactory.createLeaseToken();
		//then
		Assertions.assertTrue(token.tokenNumber().length() <= 10);
	}

	@Test
	void whenCreateLeaseToken_thenActivationWithTokenNumberMoreThan5Char() {
		//given
		//when
		Token token = activationFactory.createLeaseToken();
		//then
		Assertions.assertTrue(token.tokenNumber().length() >= 5);
	}

}