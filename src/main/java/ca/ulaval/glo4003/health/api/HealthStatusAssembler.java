package ca.ulaval.glo4003.health.api;

import ca.ulaval.glo4003.health.api.response.HealthStatusDto;
import ca.ulaval.glo4003.health.domain.HealthStatus;

import java.util.List;
import java.util.Map;

public class HealthStatusAssembler {
	public List<HealthStatusDto> toDto(Map<String, HealthStatus> healthStatusMap) {
		return healthStatusMap.entrySet().stream().map(entry -> new HealthStatusDto(entry.getValue(), entry.getKey())).toList();
	}
}
