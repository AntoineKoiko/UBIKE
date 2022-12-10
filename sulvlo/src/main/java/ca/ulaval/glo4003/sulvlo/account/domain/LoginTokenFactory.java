package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.time.LocalDateTime;
import java.util.UUID;
@Component(uniqueName = "loginTokenFactory")
public class LoginTokenFactory {
    private static final int TOKEN_MAX_VALID_MINUTES = 60;
    public Token createToken(){
        return  new Token(UUID.randomUUID().toString(), TOKEN_MAX_VALID_MINUTES, LocalDateTime.now());
    }
}
