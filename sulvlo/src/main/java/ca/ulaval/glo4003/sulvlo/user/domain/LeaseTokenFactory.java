package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.stream.IntStream;

@Component(uniqueName = "leaseTokenFactory")
public class LeaseTokenFactory {
    private static final int TOKEN_MAX_VALID_MINUTES = 1;
    private static final int MINIMUM_NUMBERS = 5;
    private static final int MAXIMUM_NUMBER = 10;

    private final Random rand;

    public LeaseTokenFactory() {
        try {
            rand = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public Token createLeaseToken() {
        return new Token(generateTokenNumber(), TOKEN_MAX_VALID_MINUTES, LocalDateTime.now());
    }

    private String generateTokenNumber() {
        int numberOfNumbers = rand.nextInt(MAXIMUM_NUMBER - MINIMUM_NUMBERS) + MINIMUM_NUMBERS;

        return IntStream.range(0, numberOfNumbers).mapToObj(val -> rand.nextInt(9))
                .map(Object::toString).reduce("", String::concat);

    }
}
