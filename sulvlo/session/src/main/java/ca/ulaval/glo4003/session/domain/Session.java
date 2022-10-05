package ca.ulaval.glo4003.session.domain;

import java.time.LocalDate;
import java.util.regex.Pattern;

public record Session(
		String code,
		LocalDate start,
		LocalDate end
) {
	private static final Pattern sessionValidator = Pattern.compile("^(A|H|E)(20\\d{2})$", Pattern.CASE_INSENSITIVE);

	public boolean isActive() {
		LocalDate today = LocalDate.now();

		return (today.isAfter(start) && today.isBefore(end)) || today.isEqual(start) || today.isEqual(end);
	}
}
