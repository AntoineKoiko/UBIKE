package ca.ulaval.glo4003.order.infra;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderRepository;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component(uniqueName = "orderRepository")
public class OrderRepositoryInMemoryImpl implements OrderRepository {

	private final Map<String, Order> orders;

	public OrderRepositoryInMemoryImpl(@Autowired(uniqueName = "orders") Map<String, Order> orders) {
		this.orders = orders;
	}

	@Override
	public void save(Order order) {
		orders.put(order.getOrderNumber(), order);
	}

	@Override
	public <E extends BuyableItem> List<E> findByUserOrderHolderWithType(User user, Class<E> buyableItemClazz) {
		return orders.values().stream().filter(order -> order.getUser().equals(user))
				.map(order -> order.getBuyableItems().stream().filter(buyableItemClazz::isInstance)
						.map(buyableItemClazz::cast).toList())
				.flatMap(List::stream).toList();
	}

	@Override
	public <E extends BuyableItem> List<E> findByUserItemHolderWithType(User user, Class<E> buyableItemClazz) {
		return orders.values().stream()
				.map(order -> order.getBuyableItems().stream().filter(buyableItemClazz::isInstance)
						.map(buyableItemClazz::cast).toList())
				.flatMap(List::stream)
				.filter(buyableItem -> buyableItem.getUserOwner().equals(user))
				.toList();
	}

	@Override
	public Order findByOrderNumberAndUser(String orderNumber, User user) {
		return Optional.ofNullable(orders.get(orderNumber)).filter(order -> order.getUser().equals(user)).orElse(null);
	}
}
