package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.email.Email;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.ContactType;

import java.util.List;

@Component(uniqueName = "activationNotificationWrapperFactory")
public class ActivationNotificationWrapperFactory {
	public Document wrapActivationNotification(ActivationNotification activationNotification) {
		if (activationNotification.getUser().identification().getContactInfo().canUse(ContactType.EMAIL)) {
			return new Email(List.of(activationNotification));
		} else {
			return activationNotification;
		}
	}
}
