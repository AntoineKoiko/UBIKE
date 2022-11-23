package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.service.dto.ClientPassDto;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class ClientPassFactoryTest {
	private final User anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	@Mock
	private InvoiceFactory invoiceFactory;
	@InjectMocks
	private PassFactory passFactory;

	@Test
	void givenPassFactory_whenIsApplicable_thenApplicableToPassDto() {
		//given
		//when
		boolean applicable = passFactory.isApplicable(ClientPassDto.class);
		//then
		Assertions.assertTrue(applicable);
	}

	@Test
	void givenPassFactory_whenCreateBuyableItems_thenApplicableToPassDto() {
		//given
		ClientPassDto clientPassDto =
				new ClientPassDto(new Idul("SEBEV"), Mockito.mock(Term.class), PassTimeDuration.OPTION_10_MINUTES,
						Frequency.UNLIMITED,
						BillingType.AFTER_EACH_MONTH);
		//when
		List<BuyableItem> buyableItems = passFactory.createBuyableItems(anyUser, clientPassDto);
		//then
		Assertions.assertTrue(buyableItems.stream().allMatch(ClientPass.class::isInstance));
	}
}