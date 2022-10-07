package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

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
		assertEquals(0, age);
	}
}