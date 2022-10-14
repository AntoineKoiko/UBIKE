package ca.ulaval.glo4003.passe.api;


import java.util.ArrayList;
import java.util.List;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.BuyableItemAssembler;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.passe.api.request.PassCreationRequest;
import ca.ulaval.glo4003.passe.api.response.PassResponse;
import ca.ulaval.glo4003.passe.domain.Frequency;
import ca.ulaval.glo4003.passe.domain.Pass;
import ca.ulaval.glo4003.passe.service.PassDto;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import ca.ulaval.glo4003.term.service.TermService;
import ca.ulaval.glo4003.user.domain.Idul;

@Component(uniqueName = "passAssembler")
public class PassAssembler extends BuyableItemAssembler<PassCreationRequest> {
	private final TermService termService;

	public PassAssembler(@Autowired(uniqueName = "termService") TermService termService) {
		super(PassCreationRequest.class);
		this.termService = termService;
	}

	@Override
	protected List<BuyableItemDto> toDtoInstance(PassCreationRequest buyableItemRequest) {
		Term term = termService.fetchSession(new TermCode(buyableItemRequest.getTerm()));
		Frequency frequency =
				(Frequency) FieldValidationUtil.validateEnum(buyableItemRequest.getFrequency(), "Frequency",
						Frequency.values());
		BillingType billingType =
				(BillingType) FieldValidationUtil.validateEnum(buyableItemRequest.getBillingType(), "billingType",
						BillingType.values());
		String forUserId =
				FieldValidationUtil.validateNotEmptyNotNullString(buyableItemRequest.getForUserId(), "forUserId");
		return List.of(
				new PassDto(new Idul(forUserId), term, buyableItemRequest.getMinutesDuration(), frequency,
						billingType));
	}

	List<PassResponse> toResponse(List<Pass> passList) {
		List<PassResponse> passResponseList = new ArrayList<>();

		for (Pass p : passList) {
			PassResponse passResponse = new PassResponse();
			passResponse.setBillingType(p.getBillingType().toString());
			passResponse.setMinutesDuration(p.getMinutesDuration());
			passResponse.setFrequency(p.getFrequency().toString());
			passResponse.setCanBeUsed(p.canBeUsed());
			passResponse.setUnpaidAmount(p.computePrice().getCan());
			passResponse.setTerm(p.getTerm().getTermCode().toString());
			passResponse.setValidtyStart(p.getTerm().getStart().toString());
			passResponse.setValidyEnd(p.getTerm().getEnd().toString());
			passResponseList.add(passResponse);
		}
		return passResponseList;
	}
}
