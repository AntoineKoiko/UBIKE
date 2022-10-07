package ca.ulaval.glo4003.order.domain;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.order.service.dto.OrderCreationDto;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.UUID;

@Component(uniqueName = "orderFactory")
public class OrderFactory {

	private final List<BuyableItemFactory<?>> buyableItemFactories;

	public OrderFactory(
			@Autowired(uniqueName = "buyableItemFactories") List<BuyableItemFactory<?>> buyableItemFactories) {
		this.buyableItemFactories = buyableItemFactories;
	}

	public Order createOrder(User user, OrderCreationDto orderCreationDto) {
		List<BuyableItem> buyableItemDtos =
				orderCreationDto.getBuyableItemDtos().stream()
						.map(buyableItemRequest -> createBuyableItems(user, buyableItemRequest)).flatMap(List::stream)
						.toList();
		return new Order(UUID.randomUUID().toString(), buyableItemDtos, user);
	}

	private List<BuyableItem> createBuyableItems(User user, BuyableItemDto buyableItemDto) {
		List<BuyableItem> buyableItems = buyableItemFactories.stream()
				.filter(buyableItemFactory -> buyableItemFactory.isApplicable(buyableItemDto.getClass()))
				.map(buyableItemFactory -> buyableItemFactory.createBuyableItems(buyableItemDto, user))
				.flatMap(List::stream)
				.toList();
		if (buyableItems.isEmpty()) {
			throw new RuntimeException("Could not map BuyableItemDto to BuyableItem");
		}
		return buyableItems;
	}
}
