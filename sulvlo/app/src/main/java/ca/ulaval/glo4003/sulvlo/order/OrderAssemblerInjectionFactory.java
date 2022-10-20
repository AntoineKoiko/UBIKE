package ca.ulaval.glo4003.sulvlo.order;

import ca.ulaval.glo4003.bike.api.assembler.PassAssembler;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.order.api.BuyableItemAssembler;

import java.util.List;

@InjectionFactory
public class OrderAssemblerInjectionFactory {
	@Component(uniqueName = "buyableItemAssemblers")
	public List<BuyableItemAssembler<?>> createBuyableItemAssemblers(
			@Autowired(uniqueName = "passAssembler") PassAssembler passAssembler) {
		return List.of(passAssembler);
	}
}
