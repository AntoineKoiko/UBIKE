package ca.ulaval.glo4003.health.api.response;

public class HealthStatusResponse {
	private String status;
	private String serviceName;

	public HealthStatusResponse() {
	}

	public HealthStatusResponse(String status, String serviceName) {
		this.status = status;
		this.serviceName = serviceName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
}
