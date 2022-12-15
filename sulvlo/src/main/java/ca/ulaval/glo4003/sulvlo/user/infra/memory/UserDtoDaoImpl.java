package ca.ulaval.glo4003.sulvlo.user.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.user.infra.UserDtoDao;
import ca.ulaval.glo4003.sulvlo.user.infra.UserInfraDto;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "userDtoDao")
public class UserDtoDaoImpl implements UserDtoDao {
	private final List<UserInfraDto> userInfraDtos;

	public UserDtoDaoImpl(@Autowired(uniqueName = "userInfraDtos") List<UserInfraDto> userInfraDtos) {
		this.userInfraDtos = userInfraDtos;
	}

	@Override
	public Optional<UserInfraDto> findByAccountUniqueId(String accountUniqueId) {
		return userInfraDtos.stream().filter(userInfraDto -> userInfraDto.accountUniqueId().equals(accountUniqueId))
				.findFirst();
	}

	@Override
	public void update(UserInfraDto userInfraDto) {
		Optional<UserInfraDto> valueToUpdate =
				userInfraDtos.stream().filter(dto -> dto.accountUniqueId().equals(userInfraDto.accountUniqueId()))
						.findFirst();
		valueToUpdate.ifPresent(userInfraDtos::remove);

		userInfraDtos.add(userInfraDto);
	}

	@Override
	public Optional<UserInfraDto> findByBikeSerialNumber(String bikeSerialNumber) {
		return userInfraDtos.stream()
				.filter(userInfraDto -> userInfraDto.ownedBikeSerialNumbers().contains(bikeSerialNumber)).findFirst();
	}
}
