package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "tripDtoDao")
public class TripDtoDaoImpl implements TripDtoDao {
    private final List<TripDto> tripDtos;

    public TripDtoDaoImpl(@Autowired(uniqueName = "tripDtos") List<TripDto> tripDtos) {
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

    @Override
    public void update(TripDto tripDto) {
        Optional<TripDto> valueToUpdate = this.tripDtos.stream()
                .filter(otherTripDto -> otherTripDto.idul().equals(tripDto.idul()))
                .filter(otherTripDto -> otherTripDto.bikeSerialNumber().equals(tripDto.bikeSerialNumber()))
                .filter(otherTripDto -> otherTripDto.fromStationName().equals(tripDto.fromStationName()))
                .findFirst();
        valueToUpdate.ifPresent(tripDtos::remove);
        tripDtos.add(tripDto);
    }
}
