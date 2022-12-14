package ca.ulaval.glo4003.sulvlo.term.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class TermCodeTest {

	@BeforeEach
	void setUp() {
	}

	@Test
	void givenInvalidTermSeason_whenNewInstance_thenTermException() {
		//given
		String invalidTermCode = "B2024";
		//when
		Executable newInstance = () -> new TermCode(invalidTermCode);
		//then
		Assertions.assertThrows(TermValidationException.class, newInstance);
	}

	@Test
	void givenInvalidTermYear_whenNewInstance_thenTermException() {
		//given
		String invalidTermYear = "A20205";
		//when
		Executable newInstance = () -> new TermCode(invalidTermYear);
		//then
		Assertions.assertThrows(TermValidationException.class, newInstance);
	}

}