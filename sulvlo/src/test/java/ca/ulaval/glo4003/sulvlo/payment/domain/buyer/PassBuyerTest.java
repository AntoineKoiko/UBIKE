package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.AccActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPass;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.OrderParamException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.getTerm;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PassBuyerTest {
	private AccountId accountId;
	private List<BasicPassOrderDto> basicPassOrderDtos;
	@Mock
	private PassWallet passWallet;
	@Mock
	private PassFactory passFactory;
	@Mock
	private AccActivationGenerator accActivationGenerator;

	@Mock
	private BillingAccount billingAccount;

	private PassBuyer passBuyer;

	@BeforeEach
	void setUp() {
		accountId = getAccountId();
		basicPassOrderDtos = new ArrayList<>();
		passBuyer = new PassBuyer(accountId, basicPassOrderDtos, passWallet, passFactory, accActivationGenerator,
				billingAccount);
	}

	@Test
	void givenPassOrderForNewTerm_whenAddPassToOrder_thenOrderIsAdded()
			throws OrderParamException, DuplicatePassOrderException {
		//given
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(getTerm(), PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passWallet.hasValidPassFor(getTerm())).thenReturn(false);
		//when
		passBuyer.addPassOrder(basicPassOrderDto);
		//then
		Assertions.assertEquals(1, basicPassOrderDtos.size());
	}

	@Test
	void givenPassOrderForOwnedTerm_whenAddPassToOrder_thenDuplicatePassOrderException() {
		//given
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(getTerm(), PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passWallet.hasValidPassFor(getTerm())).thenReturn(true);
		//when
		Executable addPassOrder = () -> passBuyer.addPassOrder(basicPassOrderDto);
		//then
		Assertions.assertThrows(DuplicatePassOrderException.class, addPassOrder);
	}

	@Test
	void givenAddedOrders_whenBuyAllPasses_thenPassesAreAddedToWallet() throws NoPaymentInfoFound {
		//given
		addOrders();
		BasicPass pass = mockPassFactory();
		//when
		passBuyer.buyAllPasses();
		//then
		verify(passWallet).addPass(List.of(pass));
	}

	private void addOrders() {
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(getTerm(), PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		basicPassOrderDtos.add(basicPassOrderDto);
	}

	private BasicPass mockPassFactory() {
		BasicPass pass = new BasicPass(getTerm(), 10,
				Frequency.UNLIMITED, BillingType.AFTER_EACH_USE, billingAccount, UUID.randomUUID().toString());
		when(passFactory.createBasicPass(any(), eq(billingAccount))).thenReturn(pass);
		return pass;
	}

	@Test
	void givenAddedOrders_whenBuyAllPasses_thenAccountActivationDocumentIsGenerated() throws NoPaymentInfoFound {
		//given
		addOrders();
		mockPassFactory();
		//when
		passBuyer.buyAllPasses();
		//then
		verify(accActivationGenerator).generateAccActivationDocument(accountId, getTerm().termCode());
	}
}