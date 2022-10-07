package ca.ulaval.glo4003.order.api.request;

import java.util.List;

public class OrderCreationRequest {
	private List<BuyableItemRequest> buyableItemRequests;

	public List<BuyableItemRequest> getBuyableItemRequests() {
		return buyableItemRequests;
	}

	public void setBuyableItemRequests(
			List<BuyableItemRequest> buyableItemRequests) {
		this.buyableItemRequests = buyableItemRequests;
	}
}
