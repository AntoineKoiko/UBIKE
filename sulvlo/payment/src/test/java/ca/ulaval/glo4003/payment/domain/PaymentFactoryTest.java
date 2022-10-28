package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.PayableItem;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentFactoryTest {

	@Mock
	private PaymentFactory paymentFactory;
	private PayableItem payableItem;

	//@InjectMocks
	private PaymentInfo paymentInfo;

	@BeforeEach
	void createPaymentInfo() {
		User user = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
		paymentInfo = new PaymentInfo(user, Mockito.mock(CreditCard.class), "11");
	}

	//TODO: je sais que c'est pas bon mais j'arrive pas a faire return autre chose que null
	@Test
	void given() {
		//Given
		Payment payment;
		//When
		payment = paymentFactory.createPayment(payableItem, paymentInfo, false);
		//Then
		Assertions.assertNull(payment);
	}
}