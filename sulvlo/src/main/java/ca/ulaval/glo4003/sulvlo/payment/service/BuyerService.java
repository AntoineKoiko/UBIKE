package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.OrderParamException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;

@Component(uniqueName = "buyerService")
public class BuyerService {
	private final PassBuyerRepository passBuyerRepository;

	public BuyerService(@Autowired(uniqueName = "passBuyerRepository") PassBuyerRepository passBuyerRepository) {
		this.passBuyerRepository = passBuyerRepository;
	}

	public void payForOrder(AccountId accountId, PaymentDto paymentDto)
			throws NoPaymentInfoFound, InvalidCreditCardException {
		PassBuyer passBuyer =
				passBuyerRepository.findByIdulAndPaymentInfoNumber(accountId, paymentDto.paymentInfoNumber());
		passBuyer.buyAllPasses();
		passBuyerRepository.update(passBuyer);
	}

	public void addToOrder(AccountId accountId, BasicPassOrderDto basicPassOrderDto)
			throws OrderParamException, DuplicatePassOrderException, InvalidCreditCardException {
		PassBuyer passBuyer = passBuyerRepository.findByAccountId(accountId);
		passBuyer.addPassOrder(basicPassOrderDto);
		passBuyerRepository.update(passBuyer);
	}
}
