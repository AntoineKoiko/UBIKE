package ca.ulaval.glo4003.order.api.request;

public record OrderCreationRequest(
        String session,
        String passe,
        Boolean instantBill
) {
}
