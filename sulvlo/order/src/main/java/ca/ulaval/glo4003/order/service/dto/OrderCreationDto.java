package ca.ulaval.glo4003.order.service.dto;

import java.util.List;

public class OrderCreationDto {
	private final List<BuyableItemDto> buyableItemDtos;

	public OrderCreationDto(List<BuyableItemDto> buyableItemDtos) {
		this.buyableItemDtos = buyableItemDtos;
	}

	public List<BuyableItemDto> getBuyableItemDtos() {
		return buyableItemDtos;
	}
}
