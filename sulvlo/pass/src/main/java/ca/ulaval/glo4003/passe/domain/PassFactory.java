package ca.ulaval.glo4003.passe.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.BuyableItemFactory;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.passe.service.PassDto;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

@Component(uniqueName = "passFactory")
public class PassFactory extends BuyableItemFactory<PassDto> {
	private static final Dollar INITIAL_DOLLAR = new Dollar(60);

	public PassFactory() {
		super(PassDto.class);
	}

	@Override
	protected List<BuyableItem> createBuyableItems(User user, PassDto buyableItemDto) {
		return List.of(new Pass(user, buyableItemDto.getSession(), buyableItemDto.getMinutesDuration(),
				buyableItemDto.getFrequency(), buyableItemDto.getBillingType(), INITIAL_DOLLAR));
	}
}
