package ca.ulaval.glo4003.order.service.dto;

public abstract class BuyableItemDto {
	private final String userId;

	protected BuyableItemDto(String userId) {
		this.userId = userId;
	}

	public String getUserId() {
		return userId;
	}
}
