package ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.CreditCardDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;


public class PaymentInfoMemoryFactory {
	private final Bank bank;

	public PaymentInfoMemoryFactory(Bank bank) {
		this.bank = bank;
	}

	public PaymentInfo createPaymentInfo(PaymentInfoInfraDto paymentInfoInfraDto) throws InvalidCreditCardException {
		CreditCardDto creditCardDto = paymentInfoInfraDto.creditCardDto();
		return new PaymentInfo(
				new CreditCard(creditCardDto.cardNumber(), creditCardDto.cardCvc(), creditCardDto.cardExpiration()),
				paymentInfoInfraDto.paymentInfoNumber(), bank);
	}
}
