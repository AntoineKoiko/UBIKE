package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LoginTokenFactoryTest {

    @InjectMocks
    private LoginTokenFactory loginTokenFactory;

    @Test
    void givenLoginTokenFactory_whenCreateToken_thenTokenIsValidFor60Minutes() {
        //given
        //when
        Token token = loginTokenFactory.createToken();
        //then
        Assertions.assertEquals(60, token.getMinutes());
    }
}