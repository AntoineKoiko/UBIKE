package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class ActivationRepositoryTest {
	private ActivationRepository activationRepository;
	private Map<String, Activation> activations;

	@BeforeEach
	void givenActivationRepository() {
		activations = new HashMap<>();
		activationRepository = new ActivationRepository(activations);
	}

	@Test
	void givenAnyActivation_whenSave_thenActivationIsAdded() {
		//given
		Activation activation = Mockito.mock(Activation.class);
		Mockito.when(activation.tokenNumber()).thenReturn(UUID.randomUUID().toString());
		//when
		activationRepository.save(activation);
		//then
		Assertions.assertTrue(activations.containsValue(activation));
	}

	@Test
	void givenActivationWithHolder_whenFindByTokenNumberWithHolderNumber_thenSameActivation() {
		//given
		Activation activation = Mockito.mock(Activation.class);
		String tokenNumber = UUID.randomUUID().toString();
		String tokenHolder = "SEBEV";
		mockActivationWithHolder(activation, tokenHolder);
		activations.put(tokenNumber, activation);
		//then
		Activation foundActivation =
				activationRepository.findByTokenNumberWithHolderNumber(tokenNumber, tokenHolder);
		//then
		Assertions.assertEquals(activation, foundActivation);
	}

	private void mockActivationWithHolder(Activation activation, String tokenHolder) {
		Identification identification = Mockito.mock(Identification.class);
		Mockito.when(identification.getIDUL()).thenReturn(new Idul(tokenHolder));
		Mockito.when(activation.getUser()).thenReturn(new User(Mockito.mock(LoginInfo.class), identification));
	}
}