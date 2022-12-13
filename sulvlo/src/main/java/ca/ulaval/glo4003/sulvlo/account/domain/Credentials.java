package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.util.Optional;

public class Credentials {
    private final String password;
    private final Email email;
    private final LoginTokenFactory loginTokenFactory;
    private Optional<Token> activeToken;

    public Credentials(String password, Email email, LoginTokenFactory loginTokenFactory, Optional<Token> token) {
        this.password = password;
        this.email = email;
        this.loginTokenFactory = loginTokenFactory;
        this.activeToken = token;
    }

    private boolean checkPassword(String otherPwd) {
        return this.password.equals(otherPwd);
    }

    private boolean checkEmail(Email otherEmail) {
        return this.email.equals(otherEmail);
    }

    public boolean compare(AccountLoginDto accountLoginDto) {
        return checkPassword(accountLoginDto.password())
                && checkEmail(accountLoginDto.email());
    }

    public boolean isValidToken(String otherTokenNumber) {
        return activeToken
                .map(token -> token.isValid(otherTokenNumber))
                .orElse(false);
    }

    public Token generateToken() {
        Token newToken = loginTokenFactory.createToken();
        this.activeToken = Optional.of(newToken);
        return newToken;
    }

    public String getPassword() {
        return password;
    }

    public Email getEmail() {
        return email;
    }

    public Optional<Token> getActiveToken() {
        return activeToken;
    }
}
