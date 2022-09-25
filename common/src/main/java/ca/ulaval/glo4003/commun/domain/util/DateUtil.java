package ca.ulaval.glo4003.commun.domain.util;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class DateUtil {

	private DateUtil() { //only util func
	}

	public static LocalDateTime getUtcNow() {
		return OffsetDateTime.now(ZoneOffset.UTC).toLocalDateTime();
	}
}
