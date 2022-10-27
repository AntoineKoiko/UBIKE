package ca.ulaval.glo4003.payment.service.assembler;

import ca.ulaval.glo4003.docgen.service.dto.ActivationAccNotificationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

@Component(uniqueName = "activationAccDtoAssembler")
public class ActivationAccDtoAssembler {

	public ActivationAccNotificationDto toDto(User user) {
		return new ActivationAccNotificationDto(user);
	}
}
