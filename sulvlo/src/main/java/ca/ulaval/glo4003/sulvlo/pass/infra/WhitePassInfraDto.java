package ca.ulaval.glo4003.sulvlo.pass.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

public record WhitePassInfraDto(AccountId accountId, String passNumber) {
}
