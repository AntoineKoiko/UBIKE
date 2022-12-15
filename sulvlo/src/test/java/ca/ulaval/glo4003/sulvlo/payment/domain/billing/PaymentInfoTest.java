package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class PaymentInfoTest {
	private final Dollar anyDollar = new Dollar(2);
	@Mock
	private Bank bank;

	@Test
	void givenPaymentInfoWithBankAndAnyDollar_whenPayFor_thenBankIsChargedByAnyDollar() {
		//given
		PaymentInfo paymentInfo = getPaymentInfo(bank);
		//when
		paymentInfo.payFor(anyDollar);
		//then
		verify(bank).chargeCreditCardFor(anyDollar, paymentInfo.creditCard());
	}
}