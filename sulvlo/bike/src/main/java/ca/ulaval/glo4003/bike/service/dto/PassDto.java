package ca.ulaval.glo4003.bike.service.dto;

import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.user.domain.Idul;

public class PassDto extends BuyableItemDto {
	public PassDto(Idul forIdul) {
		super(forIdul);
	}
}
