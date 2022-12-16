package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

import java.util.List;
import java.util.Optional;

public interface PaymentInfoRepository {
	void save(PaymentInfo paymentInfo, AccountId accountId);

	List<PaymentInfo> findPaymentInfo(AccountId accountId) throws InvalidCreditCardException;

	Optional<PaymentInfo> findPaymentInfo(String paymentInfoNumber, AccountId accountId)
			throws InvalidCreditCardException;
}
