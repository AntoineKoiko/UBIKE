package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
	User findUserByAccountId(AccountId accountId);

	void update(User user);

	Optional<User> findUserByOwnedBike(String bikeSerialNumber);

	<E extends User> List<E> findUserByType(Class<E> clazz);

	<E extends User> Optional<E> findUserByTypeAndAccountId(Class<E> clazz, AccountId accountId);
}
