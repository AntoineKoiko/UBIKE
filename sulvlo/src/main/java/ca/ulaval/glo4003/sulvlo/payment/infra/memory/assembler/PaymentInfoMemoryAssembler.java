package ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.infra.CreditCardDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;


public class PaymentInfoMemoryAssembler {
	public PaymentInfoInfraDto toDto(AccountId accountId, PaymentInfo paymentInfo) {
		CreditCard creditCard = paymentInfo.creditCard();

		return new PaymentInfoInfraDto(accountId.getUniqueId(), new CreditCardDto(creditCard.getCardNumber(),
				creditCard.getCardCvc(), creditCard.getCardExpiration()), paymentInfo.paymentInfoNumber());
	}
}
