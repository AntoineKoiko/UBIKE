package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.service.dto.PassDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.BuyableItemFactory;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.user.domain.User;
import com.google.common.collect.Lists;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component(uniqueName = "passFactory")
public class PassFactory extends BuyableItemFactory<PassDto> {
	private static final Map<Integer, Dollar> VALID_MINUTES_DURATION = Map.of(
			10, new Dollar(30), 30, new Dollar(50));
	private final InvoiceFactory invoiceFactory;

	public PassFactory(@Autowired(uniqueName = "invoiceFactory") InvoiceFactory invoiceFactory) {
		super(PassDto.class);
		this.invoiceFactory = invoiceFactory;
	}

	@Override
	protected List<BuyableItem> createBuyableItems(User user, PassDto buyableItemDto) {
		Invoice invoice =
				Optional.ofNullable(VALID_MINUTES_DURATION.get(buyableItemDto.getMinutesDuration()))
						.map(invoiceFactory::createNowInvoiceAt)
						.orElseThrow(() -> new InvalidParameterException(
								String.format("Minutes duration should be a value of this list: %s",
										VALID_MINUTES_DURATION.keySet())));
		return List.of(new Pass(user, buyableItemDto.getSession(), buyableItemDto.getMinutesDuration(),
				buyableItemDto.getFrequency(), buyableItemDto.getBillingType(), Lists.newArrayList(invoice),
				invoiceFactory));
	}
}
