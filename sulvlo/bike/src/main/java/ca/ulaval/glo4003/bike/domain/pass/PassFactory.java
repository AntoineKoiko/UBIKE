package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.service.dto.ClientPassDto;
import ca.ulaval.glo4003.bike.service.dto.PassDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.BuyableItemFactory;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.user.domain.Role;
import ca.ulaval.glo4003.user.domain.User;
import com.google.common.collect.Lists;

import java.util.ArrayList;
import java.util.List;

@Component(uniqueName = "passFactory")
public class PassFactory extends BuyableItemFactory<PassDto> {
	private final InvoiceFactory invoiceFactory;

	public PassFactory(@Autowired(uniqueName = "invoiceFactory") InvoiceFactory invoiceFactory) {
		super(PassDto.class);
		this.invoiceFactory = invoiceFactory;
	}

	@Override
	protected List<BuyableItem> createBuyableItems(User user, PassDto buyableItemDto) {
		if (user.identification().getRole().equals(Role.TECH)) {
			return List.of(new WhitePass(user, new ArrayList<>()));
		} else {
			ClientPassDto clientPassDto = (ClientPassDto) buyableItemDto;
			Dollar price = clientPassDto.getPassTimeDuration().getPrice();
			Invoice invoice = invoiceFactory.createInvoice(clientPassDto.getBillingType(), price);
			return List.of(
					new ClientPass(user, clientPassDto.getSession(), clientPassDto.getPassTimeDuration().getMinutes(),
							clientPassDto.getFrequency(), clientPassDto.getBillingType(), Lists.newArrayList(invoice),
							invoiceFactory));
		}

	}
}
