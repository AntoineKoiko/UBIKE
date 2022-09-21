package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.exception.InvalidParameterErrorException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class IdentificationTest {

	private Identification identification;

	@BeforeEach
	void givenAnyIdentification() throws InvalidParameterErrorException {
		this.identification = new Identification("anyFirstName,",
				"anyLastName", LocalDate.now(), Gender.MALE, "SEBEV12");

	}

	@Test
	void givenBirthDate_whenComputeAge_thenAgeIsDiffYears() {
		//given
		int diffAgeYears = 0;
		identification.setBirthDate(LocalDate.now());
		//when
		int age = identification.computeAge();
		//then
		assertEquals(0, age);
	}

	@Test
	void given5CharAndLessThan3Number_whenSetIdul_thenIdulIsValid() {
		//given
		String validIDUL = "MAXRW22";
		//when
		Executable runnable = () -> identification.setIDUL(validIDUL);
		//then
		assertDoesNotThrow(runnable);
	}

	@Test
	void givenLessThan5Char_whenSetIdul_thenIdulIsNotValid() {
		//given
		String invalidIDUL = "MAXR22";
		//when
		Executable runnable = () -> identification.setIDUL(invalidIDUL);
		//then
		assertThrows(InvalidParameterErrorException.class, runnable);
	}
}