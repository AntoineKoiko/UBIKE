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
	private ContactInfo contactInfo;
	private Idul idul;

	@BeforeEach
	void givenAnyIdentification() {
		contactInfo = new ContactInfo(new Email("any@mail.com"), Language.EN);
		idul = new Idul("SEBEV12");
		identification = new Identification("anyFirstName,",
				"anyLastName", LocalDate.now(), Gender.MALE, idul,
				contactInfo, Role.CLIENT);
	}

	@Test
	void givenBirthDate_whenComputeAge_thenAgeIsDiffYears() {
		//Given
		int diffAgeYears = 0;
		identification.setBirthDate(LocalDate.now());
		//When
		int age = identification.computeAge();
		//Then
		assertEquals(diffAgeYears, age);
	}

	@Test
	void givenWrongLastName1_whenCreateIdentification_thenInvalidParameterException() {
		//Given
		String wrongLastName = "Lessage43";
		//When
		Executable identificationCreationExc = () -> new Identification("Jean",
				wrongLastName, LocalDate.now(), Gender.MALE, idul, contactInfo, Role.CLIENT);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongLastName2_whenCreateIdentification_thenInvalidParameterException() {
		//Given
		String wrongLastName = "Lessage_))";
		//When
		Executable identificationCreationExc = () -> new Identification("Jean",
				wrongLastName, LocalDate.now(), Gender.MALE, idul, contactInfo, Role.CLIENT);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongFirstName1_whenCreateIdentification_thenInvalidParameterException() {
		//Given
		String wrongFirstName = "(Jean)";
		//When
		Executable identificationCreationExc = () -> new Identification(wrongFirstName,
				"Lessage", LocalDate.now(), Gender.MALE, idul, contactInfo, Role.CLIENT);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}

	@Test
	void givenWrongFirstName2_whenCreateIdentification_thenInvalidParameterException() {
		//Given
		String wrongFirstName = "Jean123";
		//When
		Executable identificationCreationExc = () -> new Identification(wrongFirstName,
				"Lessage", LocalDate.now(), Gender.MALE, idul, contactInfo, Role.CLIENT);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, identificationCreationExc);
	}
}