package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
	User findUserByAccountId(AccountId accountId) throws InvalidCreditCardException;

	void update(User user);

	Optional<User> findUserByOwnedBike(String bikeSerialNumber) throws AccountException, InvalidCreditCardException;

	<E extends User> List<E> findUserByType(Class<E> clazz) throws InvalidCreditCardException;

	<E extends User> Optional<E> findUserByTypeAndAccountId(Class<E> clazz, AccountId accountId)
			throws InvalidCreditCardException;
}
