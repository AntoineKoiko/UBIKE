package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.passe.domain.PasseType;

public record OrderDto(
        String userId,
        PasseType passeType,
        String session,
        Boolean instantBill
) {
}
