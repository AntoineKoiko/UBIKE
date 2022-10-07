package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.OrderRepository;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.List;

@Component(uniqueName = "buyableItemService")
public class BuyableItemService {
	private final OrderRepository orderRepository;
	private final UserService userService;

	public BuyableItemService(@Autowired(uniqueName = "orderRepository") OrderRepository orderRepository,
	                          @Autowired(uniqueName = "userService") UserService userService) {
		this.orderRepository = orderRepository;
		this.userService = userService;
	}

	public <E extends BuyableItem> List<E> fetchBuyableItemsForUser(Idul idul, Class<E> buyableItemClazz) {
		User user = userService.findUserByIdul(idul);
		return orderRepository.findByUserItemHolderWithType(user, buyableItemClazz);
	}
}
