package ca.ulaval.glo4003.sulvlo.app.pass;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.AccActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.PassDao;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassDtoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassMemoryFactory;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassWalletRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PassBuyerMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PassBuyerRepositoryImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@InjectionFactory
public class PassInfraInjectionFactory {
	@Component(uniqueName = "basicPassInfraDtos")
	public List<BasicPassInfraDto> createBasicPassInfraDto() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "whitePassInfraDtos")
	public List<WhitePassInfraDto> createWhitePassInfraDto(
			@Autowired(uniqueName = "accounts") List<Account> accounts) {
		return accounts.stream()
				.map(Account::getIdentification)
				.filter(identification -> identification.getRole().equals(Role.TECH))
				.map(identification -> new WhitePassInfraDto(new AccountId(identification.getIdul()),
						UUID.randomUUID().toString()))
				.collect(Collectors.toList());
	}

	@Component(uniqueName = "passBuyerRepository")
	public PassBuyerRepository createPassBuyerRepository(
			@Autowired(uniqueName = "accActivationGenerator") AccActivationGenerator accActivationGenerator,
			@Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository,
			@Autowired(uniqueName = "basicPassOrderDtoDao") BasicPassOrderDtoDao basicPassOrderDtoDao,
			@Autowired(uniqueName = "billingAccountRepository") BillingAccountRepository billingAccountRepository) {
		PassBuyerMemoryFactory passBuyerMemoryFactory =
				new PassBuyerMemoryFactory(accActivationGenerator, new PassFactory());
		return new PassBuyerRepositoryImpl(passBuyerMemoryFactory, passWalletRepository, basicPassOrderDtoDao,
				billingAccountRepository);
	}

	@Component(uniqueName = "passWalletRepository")
	public PassWalletRepository createPassWalletRepository(
			@Autowired(uniqueName = "passDao") PassDao passDao,
			@Autowired(uniqueName = "billingAccountRepository")
			BillingAccountRepository billingAccountRepository) {
		return new PassWalletRepositoryImpl(passDao, new PassDtoMemoryAssembler(), new PassMemoryFactory(),
				billingAccountRepository);
	}

}
