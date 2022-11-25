package ca.ulaval.glo4003.bike.api.assembler;


import ca.ulaval.glo4003.bike.api.request.PassCreationRequest;
import ca.ulaval.glo4003.bike.api.response.PassResponse;
import ca.ulaval.glo4003.bike.domain.pass.ClientPass;
import ca.ulaval.glo4003.bike.domain.pass.Frequency;
import ca.ulaval.glo4003.bike.domain.pass.Pass;
import ca.ulaval.glo4003.bike.domain.pass.PassTimeDuration;
import ca.ulaval.glo4003.bike.service.dto.ClientPassDto;
import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.BuyableItemAssembler;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import ca.ulaval.glo4003.term.service.TermService;
import ca.ulaval.glo4003.user.domain.Idul;

import java.util.ArrayList;
import java.util.List;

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
		PassTimeDuration passTimeDuration =
				(PassTimeDuration) FieldValidationUtil.validateEnum(buyableItemRequest.getPassTimeDuration(),
						"passTimeDuration", PassTimeDuration.values());
		return List.of(
				new ClientPassDto(new Idul(forUserId), term, passTimeDuration, frequency,
						billingType));
	}

	public List<PassResponse> toResponse(List<Pass> passes) {
		List<PassResponse> passResponseList = new ArrayList<>();

		for (Pass p : passes) {
			PassResponse passResponse = new PassResponse();
			if (p instanceof ClientPass clientPass) {
				passResponse.setBillingType(clientPass.getBillingType().toString());
				passResponse.setMinutesDuration(clientPass.getMinutesDuration());
				passResponse.setFrequency(clientPass.getFrequency().toString());
				passResponse.setCanBeUsed(clientPass.canBeUsed());
				passResponse.setUnpaidAmount(clientPass.computePrice().getCan());
				passResponse.setTerm(clientPass.getTerm().getTermCode().toString());
				passResponse.setValidtyStart(clientPass.getTerm().getStart().toString());
				passResponse.setValidyEnd(clientPass.getTerm().getEnd().toString());
				passResponseList.add(passResponse);
			} else {
				passResponse.setCanBeUsed(true);
			}
		}
		return passResponseList;
	}
}
