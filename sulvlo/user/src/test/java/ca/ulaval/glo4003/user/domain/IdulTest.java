package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;

@ExtendWith(MockitoExtension.class)
class IdulTest {

	@Test
	void givenValidIdul_thenIdulCreated() {
		Idul idul = new Idul("AUJON1");

		Assertions.assertEquals(idul.getValue(), "AUJON1");
	}

	@Test
	void givenInvalidFirstPart_whenIdulCreated_thenInvalidParameterException() {
		Executable idulCreationExc = () -> new Idul("AUJONC1");

		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

	@Test
	void givenInvalidSecondtPart_whenIdulCreated_thenInvalidParameterException() {
		Executable idulCreationExc = () -> new Idul("AUJON1234");

		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

	@Test
	void givenInvalidChar_whenIdulCreated_thenInvalidParameterException() {
		Executable idulCreationExc = () -> new Idul("AUJO)123");

		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

}