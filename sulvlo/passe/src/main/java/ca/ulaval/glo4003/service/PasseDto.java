package ca.ulaval.glo4003.service;

import ca.ulaval.glo4003.domain.PasseType;

public record PasseDto(
        String userId,
        String session,
        Boolean instantBilling,
        PasseType type
) {
}
