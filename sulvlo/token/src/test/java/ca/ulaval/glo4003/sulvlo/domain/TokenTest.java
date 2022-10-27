package ca.ulaval.glo4003.sulvlo.domain;

import ca.ulaval.glo4003.token.domain.Token;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class TokenTest {

    @Test
    void givenAnyToken_whenCheckingExpiration_thenIsNotExpired() {
        //given
        Token token = getAnyToken(60, LocalDateTime.now());
        //when
        boolean validity = token.isExpired();
        //then
        assertFalse(validity);
    }

    private Token getAnyToken(int minutes, LocalDateTime localDateTime) {
        return new Token(UUID.randomUUID().toString(), minutes, localDateTime);
    }

    @Test
    void givenOldCreatedToken_whenCheckingExpiration_thenIsExpired() {
        //given
        Token token = getAnyToken(60, LocalDateTime.now().minusHours(2));
        //when
        boolean validity = token.isExpired();
        //then
        assertTrue(validity);
    }

    @Test
    void givenRevokedToken_whenCheckingExpiration_thenIsExpired() {
        //given
        Token token = getAnyToken(60, LocalDateTime.now());
        token.revoke();
        //when
        boolean validity = token.isExpired();
        //then
        assertTrue(validity);
    }
}
