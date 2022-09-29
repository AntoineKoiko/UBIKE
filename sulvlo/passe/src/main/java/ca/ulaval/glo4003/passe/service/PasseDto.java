package ca.ulaval.glo4003.passe.service;

import ca.ulaval.glo4003.passe.domain.PasseType;

public record PasseDto(
        String userId,
        String session,
        Boolean instantBilling,
        PasseType type
) {
}
