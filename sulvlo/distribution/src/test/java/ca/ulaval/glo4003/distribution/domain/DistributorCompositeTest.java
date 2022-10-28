package ca.ulaval.glo4003.distribution.domain;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class DistributorCompositeTest {
	private List<Distributor> registeredDistributor;
	private Distributor distributorComposite;
	@Mock
	private Distributor anyDistributor;

	@BeforeEach
	void givenDistributorComposite() {
		registeredDistributor = new ArrayList<>();
		registeredDistributor.add(anyDistributor);
		distributorComposite = new DistributorComposite(registeredDistributor);
	}

	@Test
	void givenDocumentAndUserWithEmailContact_whenDistribute_thenDistributeToDistributor() {
		//given
		Document document = Mockito.mock(Document.class);
		User user = getUser();
		Mockito.when(anyDistributor.getContactTypes()).thenReturn(List.of(ContactType.EMAIL));
		//when
		distributorComposite.distribute(document, user);
		//then
		Mockito.verify(anyDistributor, Mockito.times(1)).distribute(document, user);
	}

	private static User getUser() {
		Identification identification = Mockito.mock(Identification.class);
		ContactInfo contactInfo = new ContactInfo(Mockito.mock(Email.class), Language.EN);
		Mockito.when(identification.getContactInfo()).thenReturn(contactInfo);
		return new User(Mockito.mock(LoginInfo.class), identification);
	}
}