package ca.ulaval.glo4003.health.api.response;

import ca.ulaval.glo4003.health.domain.HealthStatus;

public class HealthStatusDto {
	private HealthStatus status;
	private String serviceName;

	public HealthStatusDto() {
	}

	public HealthStatusDto(HealthStatus status, String serviceName) {
		this.status = status;
		this.serviceName = serviceName;
	}

	public HealthStatus getStatus() {
		return status;
	}

	public void setStatus(HealthStatus status) {
		this.status = status;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
}
