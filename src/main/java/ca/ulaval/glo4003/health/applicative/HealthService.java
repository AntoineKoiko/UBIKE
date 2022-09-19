package ca.ulaval.glo4003.health.applicative;

import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;
import ca.ulaval.glo4003.health.domain.HealthStatus;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HealthService {
	private final List<HealthCheckablePersistence> healthCheckablePersistences;

	public HealthService(List<HealthCheckablePersistence> healthCheckablePersistences) {
		this.healthCheckablePersistences = healthCheckablePersistences;
	}

	public Map<String, HealthStatus> checkPersistence() {
		return healthCheckablePersistences.stream()
				.collect(Collectors.toMap(healthCheckablePersistence -> healthCheckablePersistence.getClass().getName(),
						HealthCheckablePersistence::checkStatus));
	}
}
