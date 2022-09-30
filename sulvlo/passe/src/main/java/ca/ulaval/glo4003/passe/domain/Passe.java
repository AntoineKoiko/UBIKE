package ca.ulaval.glo4003.passe.domain;


import ca.ulaval.glo4003.session.domain.Session;

import java.util.UUID;

public record Passe(
		UUID id,
		String userId,
		Boolean instantBilling,
		PasseType type,
		Session session
) {
}