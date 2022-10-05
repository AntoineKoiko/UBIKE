package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.Language;
import ca.ulaval.glo4003.user.domain.User;

public class ActivationNotification implements Document {
	private final User user;

	public ActivationNotification(User user) {
		this.user = user;
	}

	@Override
	public String toPrintable(Language language) {
		return new StringBuilder().append(ActivationNotificationTraduction.MESSAGE.getFromLanguage(language))
				.append("param d'activation du velo ici").toString();
	}

	public User getUser() {
		return user;
	}
}
