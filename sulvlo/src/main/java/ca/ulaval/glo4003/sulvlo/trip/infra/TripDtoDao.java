package ca.ulaval.glo4003.sulvlo.trip.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface TripDtoDao {
    List<TripDto> findByBikeSerialNumber(String bikeSerialNumber);

    List<TripDto> findByIdul(Idul idul);

    void update(TripDto tripDto);
}
