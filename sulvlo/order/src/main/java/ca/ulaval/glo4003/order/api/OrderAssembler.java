package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.api.response.NewOrderResponse;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.order.service.dto.OrderCreationDto;

import java.util.List;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
	private final List<BuyableItemAssembler<?>> buyableItemAssemblers;

	public OrderAssembler(
			@Autowired(uniqueName = "buyableItemAssemblers") List<BuyableItemAssembler<?>> buyableItemAssemblers) {
		this.buyableItemAssemblers = buyableItemAssemblers;
	}

	public NewOrderResponse toResponse(Order order) {
		NewOrderResponse newOrderResponse = new NewOrderResponse();
		newOrderResponse.setOrderNumber(order.getOrderNumber());
		newOrderResponse.setAmount(order.computePrice().getCan());
		return newOrderResponse;
	}

	public OrderCreationDto toDto(OrderCreationRequest orderCreationRequest) {
		List<BuyableItemDto> buyableItemDtos = orderCreationRequest.getBuyableItemRequests().stream()
				.map(this::toDto)
				.flatMap(List::stream).toList();
		return new OrderCreationDto(buyableItemDtos);
	}

	private List<BuyableItemDto> toDto(BuyableItemRequest buyableItemRequest) {
		List<BuyableItemDto> buyableItemDtos = buyableItemAssemblers.stream()
				.filter(buyableItemAssembler -> buyableItemAssembler.isApplicable(buyableItemRequest.getClass()))
				.map(buyableItemAssembler -> buyableItemAssembler.toDto(buyableItemRequest))
				.flatMap(List::stream).toList();
		if (buyableItemDtos.isEmpty()) {
			throw new RuntimeException("Could not map BuyableItemRequest to any BuyableItemDto");
		}
		return buyableItemDtos;
	}
}
