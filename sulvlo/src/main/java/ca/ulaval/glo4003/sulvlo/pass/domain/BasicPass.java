package ca.ulaval.glo4003.sulvlo.pass.domain;


import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.BuyablePass;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

import java.util.concurrent.TimeUnit;

public record BasicPass(Term term, Integer freeTimeDurationMinutes, Frequency frequency, BillingType billingType,
                        BillingAccount billingAccount, String passNumber) implements Pass, BuyablePass {

	private static final float SECOND_ROUND_CEIL = 15f;
	private static final float PRICE_PER_MINUTES = 0.05f;

	@Override
	public boolean isValid() {
		return !billingAccount.hasMustBePayedInvoices() && term.isActive();
	}

	public void use(PassUsageDto passUsageDto) throws NoPaymentInfoFound {
		long totalExtraSeconds = TimeUnit.SECONDS.convert(passUsageDto.duration(), passUsageDto.timeUnit())
				- TimeUnit.SECONDS.convert(freeTimeDurationMinutes, TimeUnit.MINUTES);
		if (totalExtraSeconds > 0) {
			double extraSecondsRounded = SECOND_ROUND_CEIL * (Math.ceil(totalExtraSeconds / SECOND_ROUND_CEIL));
			double extraMinutes = Math.ceil(extraSecondsRounded / 60);
			billingAccount.addInvoice(billingType, new Dollar((float) (extraMinutes * PRICE_PER_MINUTES)));
		}
	}

	@Override
	public boolean isValidFor(Term term) {
		return !billingAccount.hasMustBePayedInvoices() && this.term.equals(term);
	}

	@Override
	public void charge(Dollar price) throws NoPaymentInfoFound {
		billingAccount.payFor(price);
	}
}
