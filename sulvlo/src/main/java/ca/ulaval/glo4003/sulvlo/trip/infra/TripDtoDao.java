package ca.ulaval.glo4003.sulvlo.trip.infra;

import java.util.List;

public interface TripDtoDao {
	List<TripInfraDto> findByBikeSerialNumber(String bikeSerialNumber);

	List<TripInfraDto> findByUniqueAccountId(String uniqueAccountId);

	void update(TripInfraDto tripInfraDto);
}
