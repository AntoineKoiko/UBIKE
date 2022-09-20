package ca.ulaval.glo4003.health.api;

import ca.ulaval.glo4003.health.api.response.HealthStatusResponse;
import ca.ulaval.glo4003.health.service.HealthStatusDto;

import java.util.List;

public class HealthStatusAssembler {
	public List<HealthStatusResponse> toResponse(List<HealthStatusDto> healthStatusDtos) {
		return healthStatusDtos.stream().map(healthStatusDto -> new HealthStatusResponse(healthStatusDto.getStatus().name(), healthStatusDto.getServiceName())).toList();
	}
}
