package ca.ulaval.glo4003.sulvlo.app.payment;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCardValidator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoService;

@InjectionFactory
public class PaymentServiceInjectionFactory {
	@Component(uniqueName = "paymentInfoService")
	public PaymentInfoService createPaymentInfoService(
			@Autowired(uniqueName = "paymentInfoRepository") PaymentInfoRepository paymentInfoRepository,
			@Autowired(uniqueName = "instaCash") CreditCardValidator creditCardValidator,
			@Autowired(uniqueName = "instaCash") Bank bank) {
		return new PaymentInfoService(paymentInfoRepository, new PaymentInfoFactory(creditCardValidator, bank));
	}

}
