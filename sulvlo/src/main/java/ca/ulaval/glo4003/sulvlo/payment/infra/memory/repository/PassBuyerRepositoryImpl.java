package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PassBuyerMemoryFactory;

import java.util.List;
import java.util.stream.Collectors;


public class PassBuyerRepositoryImpl implements PassBuyerRepository {
	private final PassBuyerMemoryFactory passBuyerMemoryFactory;
	private final PassWalletRepository passWalletRepository;
	private final BasicPassOrderDtoDao basicPassOrderDtoDao;

	private final BillingAccountRepository billingAccountRepository;

	public PassBuyerRepositoryImpl(PassBuyerMemoryFactory passBuyerMemoryFactory,
	                               PassWalletRepository passWalletRepository,
	                               BasicPassOrderDtoDao basicPassOrderDtoDao,
	                               BillingAccountRepository billingAccountRepository) {
		this.passBuyerMemoryFactory = passBuyerMemoryFactory;
		this.passWalletRepository = passWalletRepository;
		this.basicPassOrderDtoDao = basicPassOrderDtoDao;
		this.billingAccountRepository = billingAccountRepository;
	}

	@Override
	public PassBuyer findByAccountId(AccountId accountId) throws InvalidCreditCardException {
		List<BasicPassOrderInfraDto> basicPassOrderInfraDtos =
				basicPassOrderDtoDao.findByAccountIdUniqueId(accountId);
		BillingAccount billingAccount = billingAccountRepository.findAnyByAccountId(accountId);

		return passBuyerMemoryFactory.createPassBuyer(accountId, basicPassOrderInfraDtos,
				passWalletRepository.findByAccountId(accountId), billingAccount);
	}

	@Override
	public PassBuyer findByIdulAndPaymentInfoNumber(AccountId accountId, String paymentInfoNumber)
			throws InvalidCreditCardException {
		List<BasicPassOrderInfraDto> basicPassOrderInfraDtos =
				basicPassOrderDtoDao.findByAccountIdUniqueId(accountId);
		BillingAccount billingAccount =
				billingAccountRepository.findByAccountIdWithPaymentInfoNumber(accountId, paymentInfoNumber);

		return passBuyerMemoryFactory.createPassBuyer(accountId, basicPassOrderInfraDtos,
				passWalletRepository.findByAccountId(accountId), billingAccount);
	}

	@Override
	public void save(PassBuyer passBuyer) {
		basicPassOrderDtoDao.save(passBuyer.getBasicPassOrderDtos().stream()
				.map(dto -> new BasicPassOrderInfraDto(passBuyer.getAccountId(), dto.term(),
						dto.passTimeDuration(),
						dto.frequency(), dto.billingType())).collect(Collectors.toList()));

		passWalletRepository.update(passBuyer.getPassWallet());

		billingAccountRepository.update(passBuyer.getBillingAccount());
	}

	@Override
	public void update(PassBuyer passBuyer) {
		basicPassOrderDtoDao.update(passBuyer.getBasicPassOrderDtos().stream()
				.map(dto -> new BasicPassOrderInfraDto(passBuyer.getAccountId(), dto.term(),
						dto.passTimeDuration(),
						dto.frequency(), dto.billingType())).collect(Collectors.toList()));

		passWalletRepository.update(passBuyer.getPassWallet());

		billingAccountRepository.update(passBuyer.getBillingAccount());
	}
}
