package ca.ulaval.glo4003.docgen.service.dto;

import ca.ulaval.glo4003.user.domain.User;

public class ReceiptDto {
	private final User user;
	private final String total;

	public ReceiptDto(User user, String total) {
		this.user = user;
		this.total = total;
	}

	public User getUser() {
		return user;
	}

	public String getTotal() {
		return total;
	}
}
