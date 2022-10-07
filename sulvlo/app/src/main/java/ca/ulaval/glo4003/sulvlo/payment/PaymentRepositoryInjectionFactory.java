package ca.ulaval.glo4003.sulvlo.payment;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@InjectionFactory
public class PaymentRepositoryInjectionFactory {

	@Component(uniqueName = "paymentInfos")
	public Map<String, PaymentInfo> createPaymentInfos() {
		return new HashMap<>();
	}

	@Component(uniqueName = "payments")
	public List<Payment> createPayments() {
		return new ArrayList<>();
	}
}
