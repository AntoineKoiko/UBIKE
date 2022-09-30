package ca.ulaval.glo4003.passe.api;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.api.response.PasseResponse;
import ca.ulaval.glo4003.passe.domain.Passe;

import java.util.List;

@Component(uniqueName = "passeAssembler")
public class PasseAssembler {

	public List<PasseResponse> toResponse(List<Passe> passes) {
		return passes.stream().map(this::toResponse).toList();
	}

	public PasseResponse toResponse(Passe passe) {
		return new PasseResponse.PasseResponseBuilder()
				.withId(passe.id())
				.withSessionCode(passe.session().code())
				.withUserId(passe.userId())
				.withType(passe.type())
				.withInstantBilling(passe.instantBilling())
				.withValidityStart(passe.session().start())
				.withValidityEnd(passe.session().end())
				.withIsActive(passe.session().isActive())
				.build();
	}
}
