package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeDtoDao;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

import java.util.Optional;

@Component(uniqueName = "bikeRepository")
public class BikeRepositoryImpl implements BikeRepository {
    private final BikeDtoDao bikeDtoDao;
    private final BikeMemoryFactory bikeMemoryFactory;

    public BikeRepositoryImpl(@Autowired(uniqueName = "bikeDtoDao") BikeDtoDao bikeDtoDao,
                              @Autowired(uniqueName = "bikeMemoryFactory") BikeMemoryFactory bikeMemoryFactory) {
        this.bikeDtoDao = bikeDtoDao;
        this.bikeMemoryFactory = bikeMemoryFactory;
    }

    @Override
    public Optional<Bike> findBySerialNumber(String serialNumber) {
        return bikeDtoDao.findBySerialNumber(serialNumber)
                .map(bikeMemoryFactory::createBike);
    }

    @Override
    public void save(Bike bike) {
        bikeDtoDao.save(new BikeInfraDto(bike.getBikeSerialNumber()));
    }
}
