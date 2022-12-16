package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;

@Component(uniqueName = "buyerService")
public class BuyerService {
	private final PassBuyerRepository passBuyerRepository;

	public BuyerService(@Autowired(uniqueName = "passBuyerRepository") PassBuyerRepository passBuyerRepository) {
		this.passBuyerRepository = passBuyerRepository;
	}

	public void payForOrder(AccountId accountId, PaymentDto paymentDto) {
		PassBuyer passBuyer =
				passBuyerRepository.findByIdulAndPaymentInfoNumber(accountId, paymentDto.paymentInfoNumber());
		passBuyer.buyAllPasses();
		passBuyerRepository.update(passBuyer);
	}

	public void addToOrder(AccountId accountId, BasicPassOrderDto basicPassOrderDto) {
		PassBuyer passBuyer = passBuyerRepository.findByAccountId(accountId);
		passBuyer.addPassOrder(basicPassOrderDto);
		passBuyerRepository.update(passBuyer);
	}
}
