package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.app.SulvloApp;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.InvalidParameterException;

public class Account {
    private final Identification identification;
    private final Credentials credentials;

    public Account(Identification identification, Credentials credentials) {
        this.identification = identification;
        this.credentials = credentials;
    }

    public Token validateCredentials(AccountLoginDto accountLoginDto){
        if (!credentials.compare(accountLoginDto)){
            throw new RuntimeException("Invalid credentials");
        }
        return credentials.generateToken();
    }

    public void validateDuplicate(Account otherAccount){
        if (identification.compare(otherAccount.identification)){
            throw new InvalidParameterException("Duplicate account found !");
        }
    }

    public boolean validateToken(String tokenNumber){
        return !credentials.isValidToken(tokenNumber);
    }

    public boolean isUsingIdul(Idul idul){
        return identification.getIdul().equals(idul);
    }

    public Identification getIdentification() {
        return identification;
    }

    public Credentials getCredentials() {
        return credentials;
    }
}
