package ca.ulaval.glo4003.sulvlo.auth.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

class TokenTest {

	@Test
	void givenExpiredToken_whenIsExpired_thenTokenIsExpired() {
		//given
		Token token = new Token(UUID.randomUUID().toString(), 15, LocalDateTime.now().minus(30, ChronoUnit.MINUTES));
		//when
		boolean isExpired = token.isExpired();
		//then
		Assertions.assertTrue(isExpired);
	}

	@Test
	void givenNotExpiredToken_whenIsExpired_thenTokenIsNotExpired() {
		//given
		Token token = new Token(UUID.randomUUID().toString(), 15, LocalDateTime.now().minus(10, ChronoUnit.MINUTES));
		//when
		boolean isExpired = token.isExpired();
		//then
		Assertions.assertFalse(isExpired);
	}

	@Test
	void givenExpiredToken_whenIsValid_thenTokenIsNotValid() {
		//given
		String tokenNumber = UUID.randomUUID().toString();
		Token token = new Token(tokenNumber, 15, LocalDateTime.now().minus(30, ChronoUnit.MINUTES));
		//when
		boolean isValid = token.isValid(tokenNumber);
		//then
		Assertions.assertFalse(isValid);
	}

	@Test
	void givenNotExpiredToken_whenIsValid_thenTokenIsNotValid() {
		//given
		String tokenNumber = UUID.randomUUID().toString();
		Token token = new Token(tokenNumber, 15, LocalDateTime.now().minus(10, ChronoUnit.MINUTES));
		//when
		boolean isValid = token.isValid(tokenNumber);
		//then
		Assertions.assertTrue(isValid);
	}

	@Test
	void givenNotExpiredToken_whenIsValidWithDifferentTokenNumber_thenTokenIsNotValid() {
		//given
		String tokenNumber = UUID.randomUUID().toString();
		Token token = new Token(tokenNumber, 15, LocalDateTime.now().minus(10, ChronoUnit.MINUTES));
		//when
		boolean isValid = token.isValid(UUID.randomUUID().toString());
		//then
		Assertions.assertFalse(isValid);
	}

}