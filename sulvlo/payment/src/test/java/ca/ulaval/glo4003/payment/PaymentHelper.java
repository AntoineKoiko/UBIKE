package ca.ulaval.glo4003.payment;

import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.PayableItem;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.mockito.Mockito;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class PaymentHelper {

	public static Payment mockDollarPayment(Dollar dollar) {
		User user = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
		PaymentInfo paymentInfo = new PaymentInfo(user, Mockito.mock(CreditCard.class), "");
		return new Payment(user, dollar, paymentInfo, Mockito.mock(PayableItem.class));
	}

	public static YearMonth createYearMonth() {
		return YearMonth.parse("12/25", DateTimeFormatter.ofPattern("MM/yy"));
	}
}
