package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;

public interface UserRepository extends HealthCheckablePersistence {
	void save(User user);

	User findByEmail(Email email);
}
