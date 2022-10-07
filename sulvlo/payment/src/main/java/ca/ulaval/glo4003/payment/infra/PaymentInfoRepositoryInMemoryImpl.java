package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfoRepository;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Map;

@Component(uniqueName = "paymentInfoRepository")
public class PaymentInfoRepositoryInMemoryImpl implements PaymentInfoRepository {
	private final Map<String, PaymentInfo> paymentInfos;

	public PaymentInfoRepositoryInMemoryImpl(
			@Autowired(uniqueName = "paymentInfos") Map<String, PaymentInfo> paymentInfos) {
		this.paymentInfos = paymentInfos;
	}

	@Override
	public void save(PaymentInfo paymentInfo) {
		paymentInfos.put(paymentInfo.paymentInfoNumber(), paymentInfo);
	}

	@Override
	public List<PaymentInfo> findByUser(User user) {
		return paymentInfos.values().stream().filter(paymentInfo -> paymentInfo.user().equals(user)).toList();
	}

	@Override
	public PaymentInfo findByPaymentInfoNumber(String paymentInfoNumber) {
		return paymentInfos.get(paymentInfoNumber);
	}
}
