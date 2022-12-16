package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.getTerm;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BasicPassTest {
	private final int anyFreeTimeDuration = 1;
	private final String anyPassNumber = UUID.randomUUID().toString();
	@Mock
	private BillingAccount billingAccount;

	@Test
	void givenPassWithNoMustBePayedInvoiceAndCurrentTerm_whenIsValidFor_thenPassIsValid() {
		//given
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, anyPassNumber);
		when(billingAccount.hasMustBePayedInvoices()).thenReturn(false);
		//when
		boolean validForTerm = basicPass.isValidFor(getTerm());
		//then
		Assertions.assertTrue(validForTerm);
	}

	@Test
	void givenPassWithMustBePayedInvoiceAndCurrentTerm_whenIsValidFor_thenPassIsInvalid() {
		//given
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, anyPassNumber);
		when(billingAccount.hasMustBePayedInvoices()).thenReturn(true);
		//when
		boolean validForTerm = basicPass.isValidFor(getTerm());
		//then
		Assertions.assertFalse(validForTerm);
	}

	@Test
	void givenPassWithMustBePayedInvoiceAndCurrentTerm_whenIsValid_thenPassIsInvalid() {
		//given
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, anyPassNumber);
		when(billingAccount.hasMustBePayedInvoices()).thenReturn(true);
		//when
		boolean validForTerm = basicPass.isValid();
		//then
		Assertions.assertFalse(validForTerm);
	}

	@Test
	void givenPassWithNoMustBePayedInvoiceAndCurrentTerm_whenIsValid_thenPassIsValid() {
		//given
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, anyPassNumber);
		when(billingAccount.hasMustBePayedInvoices()).thenReturn(false);
		//when
		boolean validForTerm = basicPass.isValid();
		//then
		Assertions.assertFalse(validForTerm);
	}

	@Test
	void givenDollarAmountToPay_whenCharge_thenBillingAccountIsCharged() throws NoPaymentInfoFound {
		//given
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, anyPassNumber);
		Dollar dollar = new Dollar(0);
		//when
		basicPass.charge(dollar);
		//then
		verify(billingAccount).payFor(dollar);
	}

	@Test
	void givenPassUsageDto_whenUse_thenBillingAccountIsChargedWithUsage() throws NoPaymentInfoFound {
		//given
		BillingType billingType = BillingType.AFTER_EACH_USE;
		BasicPass basicPass = new BasicPass(getTerm(), anyFreeTimeDuration,
				Frequency.UNLIMITED, billingType, billingAccount, anyPassNumber);
		PassUsageDto passUsageDto = new PassUsageDto(TimeUnit.MINUTES, 10);
		//when
		basicPass.use(passUsageDto);
		//then
		verify(billingAccount).addInvoice(billingType, new Dollar(0.45f));
	}
}