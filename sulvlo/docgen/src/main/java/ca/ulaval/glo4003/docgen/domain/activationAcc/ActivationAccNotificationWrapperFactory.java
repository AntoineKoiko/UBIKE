package ca.ulaval.glo4003.docgen.domain.activationAcc;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.email.Email;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.ContactType;

import java.util.List;

@Component(uniqueName = "activationAccNotificationWrapperFactory")
public class ActivationAccNotificationWrapperFactory {
	public Document wrapActivationAccNotification(ActivationAccNotification activationAccNotification) {
		if (activationAccNotification.getUser().identification().getContactInfo().canUse(ContactType.EMAIL)) {
			return new Email(List.of(activationAccNotification));
		} else {
			return activationAccNotification;
		}
	}
}
