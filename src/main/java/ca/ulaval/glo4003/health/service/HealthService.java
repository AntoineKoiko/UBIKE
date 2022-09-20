package ca.ulaval.glo4003.health.service;

import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;

import java.util.List;

public class HealthService {
	private final List<HealthCheckablePersistence> healthCheckablePersistences;

	public HealthService(List<HealthCheckablePersistence> healthCheckablePersistences) {
		this.healthCheckablePersistences = healthCheckablePersistences;
	}

	public List<HealthStatusDto> checkPersistence() {
		return healthCheckablePersistences.stream().map(this::createHealthStatusDto).toList();
	}

	private HealthStatusDto createHealthStatusDto(HealthCheckablePersistence healthCheckablePersistence) {
		return new HealthStatusDto(healthCheckablePersistence.checkStatus(), healthCheckablePersistence.getClass().getName());
	}
}
