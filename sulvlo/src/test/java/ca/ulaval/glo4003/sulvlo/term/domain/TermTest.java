package ca.ulaval.glo4003.sulvlo.term.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class TermTest {

	private TermCode termCode;

	@BeforeEach
	void setUp() throws TermValidationException {
		termCode = new TermCode("A2022");
	}

	@Test
	void givenValidTerm_whenIsActive_thenTermIsValid() {
		//Given
		LocalDate sessionStartDate = LocalDate.now().minus(30, ChronoUnit.DAYS);
		LocalDate sessionEndDate = LocalDate.now().plus(30, ChronoUnit.DAYS);
		Term term = new Term(sessionEndDate, sessionStartDate, termCode);
		//When
		boolean isActive = term.isActive();
		//Then
		Assertions.assertTrue(isActive);
	}

	@Test
	void givenPassedTerm_whenIsActive_thenTermIsNotActive() {
		//Given
		LocalDate sessionStartDate = LocalDate.now().minus(30, ChronoUnit.DAYS);
		LocalDate sessionEndDate = LocalDate.now().minus(1, ChronoUnit.DAYS);
		Term term = new Term(sessionEndDate, sessionStartDate, termCode);
		//When
		boolean isActive = term.isActive();
		//Then
		Assertions.assertFalse(isActive);
	}

	@Test
	void givenPassedTerm_whenIsPassed_thenTermIsPassed() {
		//Given
		LocalDate sessionStartDate = LocalDate.now().minus(30, ChronoUnit.DAYS);
		LocalDate sessionEndDate = LocalDate.now().minus(1, ChronoUnit.DAYS);
		Term term = new Term(sessionEndDate, sessionStartDate, termCode);
		//When
		boolean isPassed = term.isPassed();
		//Then
		Assertions.assertTrue(isPassed);
	}

	@Test
	void givenNotPassedTerm_whenIsPassed_thenTermIsNotPassed() {
		//Given
		LocalDate sessionStartDate = LocalDate.now().minus(30, ChronoUnit.DAYS);
		LocalDate sessionEndDate = LocalDate.now().plus(1, ChronoUnit.DAYS);
		Term term = new Term(sessionEndDate, sessionStartDate, termCode);
		//When
		boolean isPassed = term.isPassed();
		//Then
		Assertions.assertFalse(isPassed);
	}
}