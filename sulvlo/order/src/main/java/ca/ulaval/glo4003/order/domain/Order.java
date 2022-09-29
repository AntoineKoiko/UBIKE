package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.passe.domain.PasseType;

import java.security.InvalidParameterException;
import java.util.UUID;
import java.util.regex.Pattern;

public record Order(
        UUID id,
        String userId,
        PasseType passeType,
        String session,
        Boolean instantBill,
        Boolean paymentComplete
) {
    private static final Pattern sessionValidator = Pattern.compile("^(A|H|E)(20\\d{2})$", Pattern.CASE_INSENSITIVE);

    public Order(UUID id, String userId, PasseType passeType, String session, Boolean instantBill, Boolean paymentComplete) {
        this.id = id;
        this.userId = userId;
        this.passeType = passeType;
        validateSession(session);
        this.session = session.toUpperCase();
        this.instantBill = instantBill;
        this.paymentComplete = paymentComplete;
    }

    private void validateSession(String session) {
        if (!sessionValidator.matcher(session).matches()) {
            throw new InvalidParameterException(String.format("Invalid Session use this format %s", sessionValidator.pattern()));
        }
    }
}
