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
		//Given
		String password = "StRonGp4ssWo_rd!";
		//When
		LoginInfo loginInfo = new LoginInfo(email, password);
		//Then
		Assertions.assertTrue(loginInfo.checkPassword(password));
	}

	@Test
	void givenDiffPassword_whenCheckPassword_thenFalse() {
		//Given
		LoginInfo loginInfo = new LoginInfo(email, "StRonGp4ssWo_rd!");
		//When
		Boolean ret = loginInfo.checkPassword("StRonGpassWo_rd!");
		//Then
		Assertions.assertFalse(ret);
	}

}