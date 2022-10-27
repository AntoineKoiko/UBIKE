package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.payment.PaymentHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentTest {

	private Sum sum;

	private Payment payement;

	@Test
	void givenSum_whenPay_PaymentIsPayed() {
		//Given
		payement = PaymentHelper.mockDollarPayment(new Dollar(30.0f));
		sum = new Sum(new Dollar(30.0f));
		//When
		payement.pay(sum);
		//Then
		Assertions.assertTrue(payement.isPayed());
	}

	@Test
	void givenWrongSum_whenPay_ThrowRunTimeError() {
		//Given
		Payment payement = PaymentHelper.mockDollarPayment(new Dollar(30.0f));
		sum = new Sum(new Dollar(25.0f));
		//When
		Executable payPayementExec = () -> payement.pay(sum);

		Assertions.assertThrows(RuntimeException.class, payPayementExec);
	}

	@Test
	void givenAlreadyPay_whenPay_ThrownRunTimeError() {
		//Given
		Payment payement = PaymentHelper.mockDollarPayment(new Dollar(30.0f));
		payement.pay(new Sum(new Dollar(30.0f)));
		//When
		Executable payPayementExec = () -> payement.pay(new Sum(new Dollar(30.0f)));
		//Then
		Assertions.assertThrows(RuntimeException.class, payPayementExec);
	}
}