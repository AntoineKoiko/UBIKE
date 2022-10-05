package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderRepository;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "orderDataService")
public class OrderDataService {
	private final OrderRepository orderRepository;

	public OrderDataService(@Autowired(uniqueName = "orderRepository") OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	public Order findCreatedOrder(String orderNumber, User user) {
		return Optional.ofNullable(orderRepository.findByOrderNumberAndUser(orderNumber, user)).orElseThrow();
	}

	public <E extends BuyableItem> List<E> findUsableItems(User user, Class<E> buyableItemClazz) {
		return orderRepository.findByUserItemHolderWithType(user, buyableItemClazz).stream()
				.filter(BuyableItem::canBeUsed)
				.toList();
	}
}
