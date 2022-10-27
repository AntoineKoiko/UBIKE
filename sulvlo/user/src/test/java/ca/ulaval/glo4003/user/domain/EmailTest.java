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
		Email email = new Email("aurelien.joncour.1@ulaval.ca");

		Assertions.assertEquals(email.toString(), "aurelien.joncour.1@ulaval.ca");
	}

	@Test
	void givenInvalidEmail_whenEmailCreated_thenInvalidParameterException() {
		Executable emailCreationExc = () -> new Email("invalid");

		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail2_whenEmailCreated_thenInvalidParameterException() {
		Executable emailCreationExc = () -> new Email("invalid@");

		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail3_whenEmailCreated_thenInvalidParameterException() {
		Executable emailCreationExc = () -> new Email("invalid@mail");

		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}

	@Test
	void givenInvalidEmail4_whenEmailCreated_thenInvalidParameterException() {
		Executable emailCreationExc = () -> new Email("invalid@mail.c");

		Assertions.assertThrows(InvalidParameterException.class, emailCreationExc);
	}
}