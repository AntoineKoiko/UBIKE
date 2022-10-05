package ca.ulaval.glo4003.passe.api;


import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.BuyableItemAssembler;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.passe.api.request.PassCreationRequest;
import ca.ulaval.glo4003.passe.domain.Frequency;
import ca.ulaval.glo4003.passe.service.PassDto;
import ca.ulaval.glo4003.session.domain.Session;
import ca.ulaval.glo4003.session.domain.SessionFactory;

import java.util.List;

@Component(uniqueName = "passAssembler")
public class PassAssembler extends BuyableItemAssembler<PassCreationRequest> {
	private final SessionFactory sessionFactory;

	public PassAssembler(@Autowired(uniqueName = "sessionFactory") SessionFactory sessionFactory) {
		super(PassCreationRequest.class);
		this.sessionFactory = sessionFactory;
	}

	@Override
	protected List<BuyableItemDto> toDtoInstance(PassCreationRequest buyableItemRequest) {
		Session session = sessionFactory.create(buyableItemRequest.getSession());
		Frequency frequency =
				(Frequency) FieldValidationUtil.validateEnum(buyableItemRequest.getFrequency(), "Frequency",
						Frequency.values());
		BillingType billingType =
				(BillingType) FieldValidationUtil.validateEnum(buyableItemRequest.getBillingType(), "billingType",
						BillingType.values());
		String forUserId =
				FieldValidationUtil.validateNotEmptyNotNullString(buyableItemRequest.getForUserId(), "forUserId");
		return List.of(
				new PassDto(forUserId, session, buyableItemRequest.getMinutesDuration(), frequency, billingType));
	}
}
