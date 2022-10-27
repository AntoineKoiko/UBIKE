package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;

import java.util.List;
import java.util.Optional;

public abstract class BuyableItemAssembler<E extends BuyableItemRequest> {

	private final Class<E> clazz;

	protected BuyableItemAssembler(Class<E> clazz) {
		this.clazz = clazz;
	}

	public List<BuyableItemDto> toDto(BuyableItemRequest buyableItemRequest) {
		return toDtoInstance(Optional.of(buyableItemRequest).filter(clazz::isInstance).map(clazz::cast).orElseThrow());
	}

	protected abstract List<BuyableItemDto> toDtoInstance(E buyableItemRequest);

	public boolean isApplicable(Class<? extends BuyableItemRequest> buyableItemRequestClazz) {
		return Optional.ofNullable(buyableItemRequestClazz).filter(clazz::isAssignableFrom).isPresent();
	}
}
