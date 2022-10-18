package ca.ulaval.glo4003.order.domain;


import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public class Order implements PayableItem {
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

	public void pay(Sum sum) {
		getBuyableItems().forEach(buyableItem -> buyableItem.pay(sum));
	}

	public Dollar computePrice() {
		return getBuyableItems().stream().map(BuyableItem::computePrice).reduce(new Dollar(0), Dollar::plus);
	}

	@Override
	public Dollar computeMinimumPrice() {
		return getBuyableItems().stream().map(BuyableItem::computeMinimumPrice).reduce(new Dollar(0), Dollar::plus);
	}

	@Override
	public User getPayee() {
		return user;
	}

	public List<BuyableItem> getBuyableItems() {
		return buyableItems;
	}
}
