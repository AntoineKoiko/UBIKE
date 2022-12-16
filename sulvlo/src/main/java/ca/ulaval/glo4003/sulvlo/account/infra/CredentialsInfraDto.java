package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.util.Optional;

public record CredentialsInfraDto(AccountId accountId, String password, Email email, Optional<Token> token) {
}
