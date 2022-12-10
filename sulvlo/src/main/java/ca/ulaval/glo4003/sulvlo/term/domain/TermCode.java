package ca.ulaval.glo4003.sulvlo.term.domain;

import com.google.common.base.Objects;

import java.security.InvalidParameterException;
import java.time.Year;
import java.util.regex.Pattern;

public class TermCode {
	private static final Pattern sessionValidator = Pattern.compile("[AEH]\\d{4}", Pattern.CASE_INSENSITIVE);
	private final Year year;
	private final TermSeason termSeason;

	public TermCode(String sessionCode) {
		if (!sessionValidator.matcher(sessionCode).matches()) {
			throw new InvalidParameterException("invalid session code");
		}
		year = Year.parse(sessionCode.substring(1));
		termSeason = TermSeason.fromSessionTypeCode(sessionCode.substring(0, 1));
	}

	public TermCode(Year year, TermSeason termSeason) {
		this.year = year;
		this.termSeason = termSeason;
	}

	public Year getYear() {
		return year;
	}

	public TermSeason getSessionSeason() {
		return termSeason;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(year, termSeason);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final TermCode that = (TermCode) o;
		return Objects.equal(year, that.year) && termSeason == that.termSeason;
	}

	@Override
	public String toString() {
		return String.format("%s%s", this.termSeason.toString(), this.year.toString());
	}
}
