package ca.ulaval.glo4003.sulvlo.pass.domain;



import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.InvoiceFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;

import java.util.ArrayList;
import java.util.UUID;

@Component(uniqueName = "passFactory")
public class PassFactory {


	public BasicPass createBasicPass(BasicPassDto basicPassDto, PaymentInfo paymentInfo) {
		InvoiceFactory invoiceFactory = new InvoiceFactory(paymentInfo);
		return new BasicPass(basicPassDto.term(), basicPassDto.passTimeDuration().getMinutes(),
						basicPassDto.frequency(), basicPassDto.billingType(),
						invoiceFactory, new ArrayList<>(), UUID.randomUUID().toString());
		}
}
