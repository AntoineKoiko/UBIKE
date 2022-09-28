package ca.ulaval.glo4003.order.domain;

public record Order(
        String userEmail,
        String passe,
        String session
) {}
