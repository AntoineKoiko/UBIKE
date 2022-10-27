package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LoginInfoTest {

	private Email email;

	@BeforeEach
	void givenAnyEmail() {
		email = new Email("user@mail.com");
	}

	@Test
	void givenSamePassword_whenCheckPassword_thenTrue() {
		String password = "StRonGp4ssWo_rd!";
		LoginInfo loginInfo = new LoginInfo(email, password);

		Assertions.assertTrue(loginInfo.checkPassword(password));
	}

	@Test
	void givenDiffPassword_whenCheckPassword_thenFalse() {
		LoginInfo loginInfo = new LoginInfo(email, "StRonGp4ssWo_rd!");

		Assertions.assertFalse(loginInfo.checkPassword("StRonGpassWo_rd!"));
	}

}