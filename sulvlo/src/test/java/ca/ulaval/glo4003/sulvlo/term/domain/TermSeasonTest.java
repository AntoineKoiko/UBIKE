package ca.ulaval.glo4003.sulvlo.term.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TermSeasonTest {

	@Test
	void givenSessionTypeCodeA_WhenGetFromSessionTypeCode_ThenSessionFallIsReturn() {
		//Given
		String sessionTypeCodeA = "A";
		//When
		TermSeason term = TermSeason.fromSessionTypeCode(sessionTypeCodeA);
		//Then
		Assertions.assertEquals(TermSeason.FALL, term);
	}

	@Test
	void givenSessionTypeCodeE_WhenGetFromSessionTypeCode_ThenSessionSummerIsReturn() {
		//Given
		String sessionTypeCodeE = "E";
		//When
		TermSeason term = TermSeason.fromSessionTypeCode(sessionTypeCodeE);
		//Then
		Assertions.assertEquals(TermSeason.SUMMER, term);
	}

	@Test
	void givenSessionTypeCodeH_WhenGetFromSessionTypeCode_ThenSessionWinterIsReturn() {
		//Given
		String sessionTypeCodeH = "H";
		//When
		TermSeason term = TermSeason.fromSessionTypeCode(sessionTypeCodeH);
		//Then
		Assertions.assertEquals(TermSeason.WINTER, term);
	}
}