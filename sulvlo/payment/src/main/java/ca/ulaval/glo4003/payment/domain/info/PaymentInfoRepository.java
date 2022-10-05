package ca.ulaval.glo4003.payment.domain.info;

import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public interface PaymentInfoRepository {

	void save(PaymentInfo paymentInfo);

	List<PaymentInfo> findByUser(User user);

	PaymentInfo findByPaymentInfoNumber(String paymentInfoNumber);
}
