package ca.ulaval.glo4003.sulvlo.trip.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface TripDtoDao {
    List<TripInfraDto> findByBikeSerialNumber(String bikeSerialNumber);

    List<TripInfraDto> findByIdul(Idul idul);

    void update(TripInfraDto tripInfraDto);
}
