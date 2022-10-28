package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class IdentificationTest {

	private Identification identification;

	@BeforeEach
	void givenAnyIdentification() {
		this.identification = new Identification("anyFirstName,",
				"anyLastName", LocalDate.now(), Gender.MALE, new Idul("SEBEV12"),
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
		assertEquals(diffAgeYears, age);
	}

	@Test
	void givenWrongLastName1_whenCreateIdentification_thenInvalidParameterException() {
		Executable identificationCreationExc = () -> new Identification("Jean",
				"Lessage43",
				LocalDate.now(), Gender.MALE, new Idul("SEBEV12"),
				new ContactInfo(new Email("any@mail.com"), Language.EN));

		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongLastName2_whenCreateIdentification_thenInvalidParameterException() {
		Executable identificationCreationExc = () -> new Identification("Jean",
				"Lessage_))",
				LocalDate.now(), Gender.MALE, new Idul("SEBEV12"),
				new ContactInfo(new Email("any@mail.com"), Language.EN));

		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongFirstName1_whenCreateIdentification_thenInvalidParameterException() {
		Executable identificationCreationExc = () -> new Identification("(Jean)",
				"Lessage",
				LocalDate.now(), Gender.MALE, new Idul("SEBEV12"),
				new ContactInfo(new Email("any@mail.com"), Language.EN));

		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongFirstName2_whenCreateIdentification_thenInvalidParameterException() {
		Executable identificationCreationExc = () -> new Identification("Jean123",
				"Lessage",
				LocalDate.now(), Gender.MALE, new Idul("SEBEV12"),
				new ContactInfo(new Email("any@mail.com"), Language.EN));

		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}
}