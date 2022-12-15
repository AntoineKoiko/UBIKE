package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

public record BasicPassOrderInfraDto(AccountId accountId, Term term, PassTimeDuration passTimeDuration,
                                     Frequency frequency,
                                     BillingType billingType) {
}
