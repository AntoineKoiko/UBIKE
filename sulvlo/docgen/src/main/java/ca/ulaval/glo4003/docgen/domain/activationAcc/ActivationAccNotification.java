package ca.ulaval.glo4003.docgen.domain.activationAcc;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.Language;
import ca.ulaval.glo4003.user.domain.User;

public class ActivationAccNotification implements Document {

	private final User user;

	public ActivationAccNotification(User user) {
		this.user = user;
	}

	@Override
	public String toPrintable(Language language) {
		return new StringBuilder()
				.append(user.identification().getFirstName())
				.append(",\n")
				.append(ActivationAccNotificationTraduction.MESSAGE.getFromLanguage(language))
				.append("\n")
				.toString();
	}

	public User getUser() {
		return user;
	}

}
