package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

public record CredentialsInfraDto(Idul idul, String password, Email email, Token token) {
}
