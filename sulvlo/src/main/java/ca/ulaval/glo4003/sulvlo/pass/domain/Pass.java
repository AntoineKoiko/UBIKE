package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

public interface Pass {
	boolean isValid();

	void use(PassUsageDto passUsageDto) throws NoPaymentInfoFound;

	String passNumber();

	boolean isValidFor(Term term);
}
