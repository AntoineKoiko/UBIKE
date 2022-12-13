package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteraction;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteractionRepository;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;

@Component(uniqueName = "bikeInteractionRepository")
public class BikeInteractionRepositoryImpl implements BikeInteractionRepository {
    private final TripDtoDao tripDtoDao;
    private final BikeInteractionMemoryAssembler bikeInteractionMemoryAssembler;

    public BikeInteractionRepositoryImpl(@Autowired(uniqueName = "tripDtoDao") TripDtoDao tripDtoDao,
                                         @Autowired(uniqueName = "bikeInteractionMemoryAssembler") BikeInteractionMemoryAssembler bikeInteractionMemoryAssembler) {
        this.tripDtoDao = tripDtoDao;
        this.bikeInteractionMemoryAssembler = bikeInteractionMemoryAssembler;
    }

    @Override
    public List<BikeInteraction> findByBikeSerialNumber(String bikeSerialNumber) {
        List<TripInfraDto> tripInfraDtos = tripDtoDao.findByBikeSerialNumber(bikeSerialNumber);
        return bikeInteractionMemoryAssembler.fromDto(tripInfraDtos);
    }
}
