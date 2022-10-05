package ca.ulaval.glo4003.passe.api;


import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.BuyableItemAssembler;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.passe.api.request.PassCreationRequest;

import java.util.List;

@Component(uniqueName = "passeAssembler")
public class PasseAssembler extends BuyableItemAssembler<PassCreationRequest> {

	protected PasseAssembler() {
		super(PassCreationRequest.class);
	}

	@Override
	protected List<BuyableItemDto> toDtoInstance(PassCreationRequest buyableItemRequest) {
		//TODO
		return null;
	}
}
