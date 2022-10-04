package ca.ulaval.glo4003.distribution.domain;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.ContactType;
import ca.ulaval.glo4003.user.domain.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class EmailLoggerDistributor implements Distributor {
	private static final Logger LOGGER = LoggerFactory.getLogger(EmailLoggerDistributor.class);

	@Override
	public void distribute(Document document, User user) {
		LOGGER.info(new StringBuilder()
				.append("SENDING EMAIL TO:")
				.append(user.identification().getContactInfo().getEmail().toString())
				.append("\n")
				.append(document.toPrintable(user.identification().getContactInfo().getLanguage()))
				.toString());
	}

	@Override
	public List<ContactType> getContactTypes() {
		return List.of(ContactType.EMAIL);
	}
}
