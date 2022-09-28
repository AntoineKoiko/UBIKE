package ca.ulaval.glo4003.order.domain;

import java.security.InvalidParameterException;
import java.util.regex.Pattern;

public record Order(
        String userEmail,
        String passe,
        String session,
        Boolean instantBill
) {
    private static final Pattern sessionValidator = Pattern.compile("^(A|H|E)(20\\d{2})$", Pattern.CASE_INSENSITIVE);

    public Order(String userEmail, String passe, String session, Boolean instantBill) {
        this.userEmail = userEmail;
        this.passe = passe;
        validateSession(session);
        this.session = session;
        this.instantBill = instantBill;
    }

    private void validateSession(String session) {
        if (!sessionValidator.matcher(session).matches()) {
            throw new InvalidParameterException(String.format("Invalid Session use this format %s", sessionValidator.pattern()));
        }
    }
}
