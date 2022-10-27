package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Optional;

public abstract class BuyableItemFactory<T extends BuyableItemDto> {
	private final Class<T> buyableItemDtoClazz;

	protected BuyableItemFactory(Class<T> buyableItemDtoClazz) {
		this.buyableItemDtoClazz = buyableItemDtoClazz;
	}

	public List<BuyableItem> createBuyableItems(BuyableItemDto buyableItemDto, User user) {
		return createBuyableItems(user,
				Optional.of(buyableItemDto).filter(buyableItemDtoClazz::isInstance).map(buyableItemDtoClazz::cast)
						.orElseThrow());
	}

	protected abstract List<BuyableItem> createBuyableItems(User user, T buyableItemDto);

	public boolean isApplicable(Class<? extends BuyableItemDto> otherBuyableItemDtoCLazz) {
		return Optional.ofNullable(otherBuyableItemDtoCLazz).filter(buyableItemDtoClazz::isAssignableFrom).isPresent();
	}
}
