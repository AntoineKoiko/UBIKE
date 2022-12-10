package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;

import java.util.List;
import java.util.stream.Collectors;

public class TripDtoDaoImpl implements TripDtoDao {
    private final List<TripDto> tripDtos;

    public TripDtoDaoImpl(List<TripDto> tripDtos) {
        this.tripDtos = tripDtos;
    }

    @Override
    public List<TripDto> findByBikeSerialNumber(String bikeSerialNumber) {
        return tripDtos.stream().filter(tripDto -> tripDto.bikeSerialNumber().equalsIgnoreCase(bikeSerialNumber)).collect(Collectors.toList());
    }

    @Override
    public List<TripDto> findByIdul(Idul idul) {
        return tripDtos.stream().filter(tripDto -> tripDto.idul().equals(idul)).collect(Collectors.toList());
    }
}
