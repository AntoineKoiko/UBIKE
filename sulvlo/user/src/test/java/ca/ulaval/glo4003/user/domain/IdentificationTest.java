package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class IdentificationTest {

	private Identification identification;

	@BeforeEach
	void givenAnyIdentification() {
		this.identification = new Identification("anyFirstName,",
				"anyLastName", LocalDate.now(), Gender.MALE, "SEBEV12",
				new ContactInfo(new Email("any@mail.com"), Language.EN));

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
		assertThrows(InvalidParameterException.class, runnable);
	}
}