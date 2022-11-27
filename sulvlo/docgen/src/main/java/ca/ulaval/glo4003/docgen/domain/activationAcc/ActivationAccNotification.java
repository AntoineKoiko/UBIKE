package ca.ulaval.glo4003.docgen.domain.activationAcc;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.User;

public class ActivationAccNotification implements Document {

	private static final String activationAccNotification = "Votre compte SULVLO est maintenant actif.";
	private final User user;

	public ActivationAccNotification(User user) {
		this.user = user;
	}

	@Override
	public String toPrintable() {
		return user.identification().getFirstName() +
				",\n" +
				activationAccNotification +
				"\n";
	}

	public User getUser() {
		return user;
	}

}
