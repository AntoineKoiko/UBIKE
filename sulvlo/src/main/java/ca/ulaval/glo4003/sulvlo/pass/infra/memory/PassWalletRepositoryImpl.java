package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.*;
import ca.ulaval.glo4003.sulvlo.pass.infra.PassDao;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

import java.util.ArrayList;
import java.util.List;


public class PassWalletRepositoryImpl implements PassWalletRepository {
	private final PassDao passDao;
	private final PassDtoMemoryAssembler passDtoMemoryAssembler;
	private final PassMemoryFactory passMemoryFactory;
	private final BillingAccountRepository billingAccountRepository;

	public PassWalletRepositoryImpl(PassDao passDao,
	                                PassDtoMemoryAssembler passDtoMemoryAssembler,
	                                PassMemoryFactory passMemoryFactory,
	                                BillingAccountRepository billingAccountRepository) {
		this.passDao = passDao;
		this.passDtoMemoryAssembler = passDtoMemoryAssembler;
		this.passMemoryFactory = passMemoryFactory;
		this.billingAccountRepository = billingAccountRepository;
	}

	@Override
	public PassWallet findByAccountId(AccountId accountId) throws InvalidCreditCardException {
		BillingAccount billingAccount = billingAccountRepository.findAnyByAccountId(accountId);

		List<BasicPass> basicPasses = passDao.findBasicPassByAccoundUniqueId(accountId).stream()
				.map(dto -> passMemoryFactory.createBasicPass(dto, billingAccount)).toList();
		List<WhitePass> whitePasses = passMemoryFactory.createWhitePass(passDao.findWhitePassByAccountUniqueId(
				accountId));

		ArrayList<Pass> passes = new ArrayList<>();

		passes.addAll(basicPasses);
		passes.addAll(whitePasses);

		return new PassWallet(passes, accountId);
	}

	@Override
	public void update(PassWallet passWallet) {
		passWallet.getPasses().stream()
				.filter(WhitePass.class::isInstance)
				.map(WhitePass.class::cast)
				.forEach(whitePass -> passDao.update(
						passDtoMemoryAssembler.toDto(whitePass, passWallet.getAccountId())));

		passWallet.getPasses().stream()
				.filter(BasicPass.class::isInstance)
				.map(BasicPass.class::cast)
				.forEach(basicPass -> passDao.update(
						passDtoMemoryAssembler.toDto(basicPass, passWallet.getAccountId())));
	}
}
