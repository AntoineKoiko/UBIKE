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
		//Given
		String validIdul = "AUJON1";
		//When
		Idul idul = new Idul(validIdul);
		//Then
		Assertions.assertEquals(idul.getValue(), validIdul);
	}

	@Test
	void givenInvalidFirstPart_whenIdulCreated_thenInvalidParameterException() {
		//Given
		String invalidIdul = "AUJONC1";
		//When
		Executable idulCreationExc = () -> new Idul(invalidIdul);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

	@Test
	void givenInvalidSecondtPart_whenIdulCreated_thenInvalidParameterException() {
		//Given
		String invalidIdul = "AUJON1234";
		//When
		Executable idulCreationExc = () -> new Idul(invalidIdul);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

	@Test
	void givenInvalidChar_whenIdulCreated_thenInvalidParameterException() {
		//Given
		String invalidIdul = "AUJO)123";
		//When
		Executable idulCreationExc = () -> new Idul(invalidIdul);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, idulCreationExc);
	}

}