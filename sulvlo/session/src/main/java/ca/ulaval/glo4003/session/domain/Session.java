package ca.ulaval.glo4003.session.domain;

import java.time.LocalDate;

public record Session(
		String code,
		LocalDate start,
		LocalDate end
) {
	public boolean isActive() {
		LocalDate today = LocalDate.now();

		if ((today.isAfter(start) && today.isBefore(end)) || today.isEqual(start) || today.isEqual(end)) {
			return true;
		}
		return false;
	}
}
