package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteraction;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteractionRepository;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;

import java.util.List;

public class BikeInteractionRepositoryImpl implements BikeInteractionRepository {
    private final TripDtoDao tripDtoDao;
    private final BikeInteractionAssembler bikeInteractionAssembler;

    public BikeInteractionRepositoryImpl(TripDtoDao tripDtoDao, BikeInteractionAssembler bikeInteractionAssembler) {
        this.tripDtoDao = tripDtoDao;
        this.bikeInteractionAssembler = bikeInteractionAssembler;
    }

    @Override
    public List<BikeInteraction> findByBikeSerialNumber(String bikeSerialNumber) {
        List<TripDto> tripDtos = tripDtoDao.findByBikeSerialNumber(bikeSerialNumber);
        return bikeInteractionAssembler.fromDto(tripDtos);
    }
}
