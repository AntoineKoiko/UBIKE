package ca.ulaval.glo4003.distribution.domain;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.ContactType;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

@Component(uniqueName = "distributorComposite")
public class DistributorComposite implements Distributor {
	private final List<Distributor> registeredDistributor;

	public DistributorComposite(@Autowired(uniqueName = "distributors") List<Distributor> registeredDistributor) {
		this.registeredDistributor = registeredDistributor;
	}

	@Override
	public void distribute(Document document, User user) {
		registeredDistributor.stream().filter(distributor -> user
						.identification().getContactInfo().canUse(distributor.getContactTypes()))
				.forEachOrdered(distributor -> distributor.distribute(document, user));
	}

	@Override
	public List<ContactType> getContactTypes() {
		return registeredDistributor.stream().map(Distributor::getContactTypes).flatMap(List::stream).toList();
	}
}
