package ca.ulaval.glo4003.sulvlo.pass.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

public record BasicPassInfraDto(Term term, Integer freeTimeDurationMinutes, Frequency frequency,
                                BillingType billingType, AccountId accountId, String passNumber) {
}
