package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.common.domain.util.DateUtil;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public record Auth(String token, int minutes, LocalDateTime createdOn, String userId) {
	public boolean isExpired() {
		return ChronoUnit.MINUTES.between(createdOn, DateUtil.getUtcNow().toLocalTime()) > minutes;
	}
}
