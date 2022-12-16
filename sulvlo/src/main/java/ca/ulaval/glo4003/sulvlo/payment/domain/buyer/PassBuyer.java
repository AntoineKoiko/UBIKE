package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.AccActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.Pass;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.OrderParamException;

import java.util.ArrayList;
import java.util.List;

public class PassBuyer {
	private final AccountId accountId;
	private final List<BasicPassOrderDto> basicPassOrderDtos;
	private final PassWallet passWallet;
	private final PassFactory passFactory;
	private final AccActivationGenerator accActivationGenerator;

	private final BillingAccount billingAccount;

	public PassBuyer(AccountId accountId, List<BasicPassOrderDto> basicPassOrderDtos, PassWallet passWallet,
	                 PassFactory passFactory, AccActivationGenerator accActivationGenerator,
	                 BillingAccount billingAccount) {
		this.accountId = accountId;
		this.basicPassOrderDtos = basicPassOrderDtos;
		this.passWallet = passWallet;
		this.passFactory = passFactory;
		this.accActivationGenerator = accActivationGenerator;
		this.billingAccount = billingAccount;
	}

	public void addPassOrder(BasicPassOrderDto passDto) throws DuplicatePassOrderException, OrderParamException {
		if (basicPassOrderDtos.stream().anyMatch(basicPassDto -> basicPassDto.term().equals(passDto.term()))) {
			throw new DuplicatePassOrderException("Duplicate pass on term");

		} else if (passWallet.hasValidPassFor(passDto.term())) {
			throw new DuplicatePassOrderException("Already an active pass for this term");

		} else if (passDto.term().isPassed()) {
			throw new OrderParamException("Selected term must be now or in the future");
		}

		basicPassOrderDtos.add(passDto);
	}

	public void buyAllPasses() throws NoPaymentInfoFound {
		List<Pass> newPasses = new ArrayList<>();

		for (BasicPassOrderDto basicPassDto : basicPassOrderDtos) {
			var pass = passFactory.createBasicPass(basicPassDto, billingAccount);
			pass.charge(basicPassDto.passTimeDuration().getPrice());
			accActivationGenerator.generateAccActivationDocument(accountId, basicPassDto.term().termCode());
			newPasses.add(pass);
		}

		passWallet.addPass(newPasses);
		basicPassOrderDtos.clear();
	}

	public AccountId getAccountId() {
		return accountId;
	}

	public List<BasicPassOrderDto> getBasicPassOrderDtos() {
		return basicPassOrderDtos;
	}

	public PassWallet getPassWallet() {
		return passWallet;
	}

	public BillingAccount getBillingAccount() {
		return billingAccount;
	}
}
