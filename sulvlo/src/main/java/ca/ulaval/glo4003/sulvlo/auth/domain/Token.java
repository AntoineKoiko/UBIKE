package ca.ulaval.glo4003.sulvlo.auth.domain;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Token {
    private final String tokenNumber;
    private final int minutes;
    private final LocalDateTime createdOn;

    public Token(String tokenNumber, int minutes, LocalDateTime createdOn) {
        this.tokenNumber = tokenNumber;
        this.minutes = minutes;
        this.createdOn = createdOn;
    }

    private boolean isExpired() {
        return ChronoUnit.MINUTES.between(createdOn, LocalDateTime.now()) > minutes;
    }

    public String tokenNumber() {
        return tokenNumber;
    }

    public boolean isValid(String otherTokenNumber) {
        return !isExpired()
                && tokenNumber.equals(otherTokenNumber);
    }

    public int getMinutes() {
        return minutes;
    }
}