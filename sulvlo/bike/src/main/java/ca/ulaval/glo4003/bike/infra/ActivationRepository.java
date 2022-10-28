package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.token.domain.TokenRepository;

import java.util.Map;
import java.util.Optional;

@Component(uniqueName = "activationRepository")
public class ActivationRepository implements TokenRepository<Activation> {
	private final Map<String, Activation> activations;

	public ActivationRepository(@Autowired(uniqueName = "activations") Map<String, Activation> activations) {
		this.activations = activations;
	}

	@Override
	public void save(Activation activation) {
		activations.put(activation.tokenNumber(), activation);
	}

	@Override
	public Activation findByTokenNumberWithHolderNumber(String tokenNumber, String holderNumber) {
		return Optional.ofNullable(activations.get(tokenNumber))
				.filter(activation -> activation.getUser().identification().getIDUL().getValue().equals(holderNumber))
				.orElse(null);
	}

	public Activation findWithHolderNumber(String holderNumber) {
		return activations.values().stream()
				.filter(activation -> activation.getUser().identification().getIDUL().getValue().equals(holderNumber))
				.filter(activation -> !activation.isExpired()).findFirst().orElse(null);

	}
}
