package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeDao;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

import java.util.Optional;

@Component(uniqueName = "bikeRepository")
public class BikeRepositoryImpl implements BikeRepository {
    private final BikeDao bikeDao;
    private final BikeMemoryFactory bikeMemoryFactory;

    public BikeRepositoryImpl(@Autowired(uniqueName = "bikeDao") BikeDao bikeDao,
                              @Autowired(uniqueName = "bikeMemoryFactory") BikeMemoryFactory bikeMemoryFactory) {
        this.bikeDao = bikeDao;
        this.bikeMemoryFactory = bikeMemoryFactory;
    }

    @Override
    public Optional<Bike> findBySerialNumber(String serialNumber) {
        return bikeDao.findBySerialNumber(serialNumber)
                .map(bikeMemoryFactory::createBike);
    }

    @Override
    public void save(Bike bike) {
        bikeDao.save(new BikeInfraDto(bike.getBikeSerialNumber()));
    }
}
