package ca.ulaval.glo4003.distribution.domain;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.ContactType;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public interface Distributor {
	void distribute(Document document, User user);

	List<ContactType> getContactTypes();
}
