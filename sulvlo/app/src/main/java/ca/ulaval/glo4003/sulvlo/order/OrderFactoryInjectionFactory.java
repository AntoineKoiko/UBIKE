package ca.ulaval.glo4003.sulvlo.order;

import ca.ulaval.glo4003.bike.domain.pass.PassFactory;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.order.domain.BuyableItemFactory;

import java.util.List;

@InjectionFactory
public class OrderFactoryInjectionFactory {

	@Component(uniqueName = "buyableItemFactories")
	public List<BuyableItemFactory<?>> createBuyableItemFactories(
			@Autowired(uniqueName = "passFactory") PassFactory passFactory) {
		return List.of(passFactory);
	}
}
