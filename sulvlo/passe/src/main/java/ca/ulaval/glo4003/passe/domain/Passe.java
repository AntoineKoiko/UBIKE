package ca.ulaval.glo4003.passe.domain;


import java.time.LocalDate;
import java.util.UUID;

public record Passe(
		UUID id,
		String userId,
		Boolean instantBilling,
		PasseType type,
		LocalDate validityStart,
		LocalDate validityEnd
) {
}