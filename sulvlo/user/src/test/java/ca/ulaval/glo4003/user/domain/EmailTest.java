package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;

@ExtendWith(MockitoExtension.class)
class EmailTest {

	@Test
	void givenValidEmail_whenEmailCreated_thenEmailCreated() {
		//Given
		String validEmail = "aurelien.joncour.1@ulaval.ca";
		//When
		Email email = new Email(validEmail);
		//Then
		Assertions.assertEquals(email.toString(), validEmail);
	}

	@Test
	void givenInvalidEmail_whenEmailCreated_thenInvalidParameterException() {
		//Given
		String invalidEmail = "invalid";
		//When
		Executable emailCreationExc = () -> new Email(invalidEmail);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail2_whenEmailCreated_thenInvalidParameterException() {
		//Given
		String invalidEmail = "invalid@";
		//When
		Executable emailCreationExc = () -> new Email(invalidEmail);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail3_whenEmailCreated_thenInvalidParameterException() {
		//Given
		String invalidEmail = "invalid@mail";
		//When
		Executable emailCreationExc = () -> new Email(invalidEmail);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail4_whenEmailCreated_thenInvalidParameterException() {
		//Given
		String invalidEmail = "invalid@mail.c";
		//When
		Executable emailCreationExc = () -> new Email(invalidEmail);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}
}