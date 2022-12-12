package ca.ulaval.glo4003.sulvlo.pass.domain;


import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

public record BasicPassOrderDto(Term term, PassTimeDuration passTimeDuration, Frequency frequency,
                                BillingType billingType) {

}
