package ca.ulaval.glo4003.sulvlo.user.infra;

import java.util.Optional;

public interface UserDtoDao {
	Optional<UserInfraDto> findByAccountUniqueId(String accountUniqueId);

	void update(UserInfraDto userInfraDto);

	Optional<UserInfraDto> findByBikeSerialNumber(String bikeSerialNumber);
}
