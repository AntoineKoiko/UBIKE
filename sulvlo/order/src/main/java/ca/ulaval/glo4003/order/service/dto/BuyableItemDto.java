package ca.ulaval.glo4003.order.service.dto;

import ca.ulaval.glo4003.user.domain.Idul;

public abstract class BuyableItemDto {
	private final Idul forIdul;

	protected BuyableItemDto(Idul forIdul) {
		this.forIdul = forIdul;
	}

	public Idul getForIdul() {
		return forIdul;
	}
}
