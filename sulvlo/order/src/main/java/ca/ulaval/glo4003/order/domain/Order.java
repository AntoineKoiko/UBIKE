package ca.ulaval.glo4003.order.domain;


import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public class Order {
	private final String orderNumber;
	private final List<BuyableItem> buyableItems;
	private final User user;

	public Order(String orderNumber, List<BuyableItem> buyableItems, User user) {
		this.orderNumber = orderNumber;
		this.buyableItems = buyableItems;
		this.user = user;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public User getUser() {
		return user;
	}

	public Price computePrice() {
		return getBuyableItems().stream().map(BuyableItem::computePrice).reduce(new Price(0), Price::plus);
	}

	public List<BuyableItem> getBuyableItems() {
		return buyableItems;
	}

	public void pay(Price price) {
		getBuyableItems().stream().forEach(buyableItem -> buyableItem.payFor(price));
	}
}
