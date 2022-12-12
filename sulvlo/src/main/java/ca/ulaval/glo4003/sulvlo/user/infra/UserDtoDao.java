package ca.ulaval.glo4003.sulvlo.user.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

public interface UserDtoDao {
    Optional<UserInfraDto> findByIdul(Idul idul);

    void update(UserInfraDto userInfraDto);

    Optional<UserInfraDto> findByBikeSerialNumber(String bikeSerialNumber);
}
