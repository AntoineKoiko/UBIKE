package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User findUserByIdul(Idul idul);

    void update(User user);

    Optional<User> findUserByOwnedBike(String bikeSerialNumber);

    <E extends User> List<E> findUserByType(Class<E> clazz);
}
