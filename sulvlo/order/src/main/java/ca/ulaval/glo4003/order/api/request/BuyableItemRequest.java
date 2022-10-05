package ca.ulaval.glo4003.order.api.request;

public abstract class BuyableItemRequest {
	private String forUserId;

	public String getForUserId() {
		return forUserId;
	}

	public void setForUserId(String forUserId) {
		this.forUserId = forUserId;
	}
}
