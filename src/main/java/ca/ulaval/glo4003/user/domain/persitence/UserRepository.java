package ca.ulaval.glo4003.user.domain.persitence;

import ca.ulaval.glo4003.common.data.object.Email;
import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;
import ca.ulaval.glo4003.user.domain.User;

public interface UserRepository extends HealthCheckablePersistence {
	void save(User user);

	User findByEmail(Email email);
}
