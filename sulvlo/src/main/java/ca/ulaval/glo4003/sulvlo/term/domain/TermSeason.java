package ca.ulaval.glo4003.sulvlo.term.domain;

import java.util.Arrays;

public enum TermSeason {
	FALL("A"),
	SUMMER("E"),
	WINTER("H");
	private final String sessionTypeCode;

	TermSeason(String sessionTypeCode) {
		this.sessionTypeCode = sessionTypeCode;
	}

	public static TermSeason fromSessionTypeCode(String code) {
		return Arrays.stream(TermSeason.values()).filter(termSeason -> termSeason.sessionTypeCode.equals(code))
				.findFirst().orElseThrow();
	}
}
