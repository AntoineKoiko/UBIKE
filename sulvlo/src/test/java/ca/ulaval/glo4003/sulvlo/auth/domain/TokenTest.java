package ca.ulaval.glo4003.sulvlo.auth.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class TokenTest {
    @Test
    void givenValidTokenNumberToExpiredToken_whenIsValid_thenTokenIsNotValid() {
        //given
        String tokenNumber = UUID.randomUUID().toString();
        Token token = new Token(tokenNumber, 0, LocalDateTime.now().minusMinutes(1));
        //when
        boolean isValid = token.isValid(tokenNumber);
        //then
        Assertions.assertFalse(isValid);
    }

    @Test
    void givenInvalidValidTokenNumberToToken_whenIsValid_thenTokenIsNotValid() {
        //given
        String tokenNumber = UUID.randomUUID().toString();
        Token token = new Token(UUID.randomUUID().toString(), 10, LocalDateTime.now());
        //when
        boolean isValid = token.isValid(tokenNumber);
        //then
        Assertions.assertFalse(isValid);
    }

    @Test
    void givenValidTokenNumberToTokenAndIsNotExpired_whenIsValid_thenTokenIsValid() {
        //given
        String tokenNumber = UUID.randomUUID().toString();
        Token token = new Token(tokenNumber, 10, LocalDateTime.now());
        //when
        boolean isValid = token.isValid(tokenNumber);
        //then
        Assertions.assertTrue(isValid);
    }

}