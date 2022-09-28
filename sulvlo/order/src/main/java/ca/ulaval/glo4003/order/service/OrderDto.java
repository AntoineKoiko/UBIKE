package ca.ulaval.glo4003.order.service;

public record OrderDto(
        String userId,
        String passe,
        String session,
        Boolean instantBill
) {
}
