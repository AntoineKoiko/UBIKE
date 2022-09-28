package ca.ulaval.glo4003.order.service;

public record OrderDto(
        String userEmail,
        String passe,
        String session,
        Boolean instantBill
) {
}
