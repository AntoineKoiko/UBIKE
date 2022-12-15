package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "tripDtoDao")
public class TripDtoDaoImpl implements TripDtoDao {
	private final List<TripInfraDto> tripInfraDtos;

	public TripDtoDaoImpl(@Autowired(uniqueName = "tripInfraDtos") List<TripInfraDto> tripInfraDtos) {
		this.tripInfraDtos = tripInfraDtos;
	}

	@Override
	public List<TripInfraDto> findByBikeSerialNumber(String bikeSerialNumber) {
		return tripInfraDtos.stream().filter(tripDto -> tripDto.bikeSerialNumber().equalsIgnoreCase(bikeSerialNumber))
				.collect(Collectors.toList());
	}

	@Override
	public List<TripInfraDto> findByUniqueAccountId(String accountUniqueId) {
		return tripInfraDtos.stream().filter(tripDto -> tripDto.accountUniqueId().equals(accountUniqueId))
				.collect(Collectors.toList());
	}

	@Override
	public void update(TripInfraDto tripInfraDto) {
		Optional<TripInfraDto> valueToUpdate = this.tripInfraDtos.stream()
				.filter(otherTripDto -> otherTripDto.accountUniqueId().equals(tripInfraDto.accountUniqueId()))
				.filter(otherTripDto -> otherTripDto.bikeSerialNumber().equals(tripInfraDto.bikeSerialNumber()))
				.filter(otherTripDto -> otherTripDto.fromStationName().equals(tripInfraDto.fromStationName()))
				.findFirst();

		valueToUpdate.ifPresent(tripInfraDtos::remove);

		tripInfraDtos.add(tripInfraDto);
	}
}
