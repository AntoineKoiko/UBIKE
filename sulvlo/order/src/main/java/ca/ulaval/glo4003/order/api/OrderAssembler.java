package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.order.service.dto.OrderCreationDto;

import java.util.List;
import java.util.stream.Collectors;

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
		return newOrderResponse;
	}

	public OrderCreationDto toDto(OrderCreationRequest orderCreationRequest) {
		List<BuyableItemDto> buyableItemDtos =
				orderCreationRequest.getBuyableItemRequests().stream()
						.map(buyableItemRequest -> toDto(buyableItemRequest)).flatMap(List::stream).toList();
		return new OrderCreationDto(buyableItemDtos);
	}

	private List<BuyableItemDto> toDto(BuyableItemRequest buyableItemRequest) {
		return buyableItemAssemblers.stream()
				.filter(buyableItemAssembler -> buyableItemAssembler.isApplicable(buyableItemRequest.getClass()))
				.map(buyableItemAssembler -> buyableItemAssembler.toDto(buyableItemRequest))
				.flatMap(List::stream)
				.collect(Collectors.toList());
	}
}
