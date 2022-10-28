package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthFactoryTest {
	@InjectMocks
	private AuthFactory authFactory;

	@Test
	void givenUser_whenCreateAuth_thenAuthValidFor60Min() {
		//given
		User user = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
		//when
		Auth auth = authFactory.createAuth(user);
		//then
		Assertions.assertEquals(60, auth.minutes());
	}
}