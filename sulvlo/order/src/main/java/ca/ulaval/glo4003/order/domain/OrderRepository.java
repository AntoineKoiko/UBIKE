package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public interface OrderRepository {
	void save(Order order);

	Order findByOrderNumber(String orderNumber);

	<E extends BuyableItem> List<E> findByUserOrderHolderWithType(User user, Class<E> buyableItemClazz);

	<E extends BuyableItem> List<E> findByUserItemHolderWithType(User user, Class<E> buyableItemClazz);
}
