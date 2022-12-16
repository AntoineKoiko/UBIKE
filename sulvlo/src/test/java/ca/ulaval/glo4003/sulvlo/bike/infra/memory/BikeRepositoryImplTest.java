package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeBatteryHubSimulator;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteractionRepository;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeDtoDao;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripDtoDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BikeRepositorySmokeTest {
    private BikeBatteryHub bikeBatteryHub;
    private BikeRepository bikeRepository;

    @BeforeEach
    void setup() {
        BikeDtoDao bikeDtoDao = new BikeDaoImpl(new ArrayList<>());

        TripDtoDao tripDtoDao = new TripDtoDaoImpl(new ArrayList<>());
        BikeInteractionRepository bikeInteractionRepository =
                new BikeInteractionRepositoryImpl(tripDtoDao, new BikeInteractionMemoryAssembler());
        bikeBatteryHub = new BikeBatteryHubSimulator(bikeInteractionRepository);
        BikeMemoryFactory bikeMemoryFactory = new BikeMemoryFactory(bikeBatteryHub);
        bikeRepository = new BikeRepositoryImpl(bikeDtoDao, bikeMemoryFactory);
    }

    @Test
    void givenNotRegisteredBikeSerialNUmber_whenFindByBikeSerailNumber_thenResultIsEmpty() {
        //given
        String bikeSerialNumber = "1234";
        //when
        Optional<Bike> bike = bikeRepository.findBySerialNumber(bikeSerialNumber);
        //then
        Assertions.assertTrue(bike.isEmpty());
    }

    @Test
    void givenValidBike_whenSaveBike_thenBikeIsRegistered() {
        //given
        String bikeSerialNumber = "1234";
        Bike bike = new Bike(bikeSerialNumber, bikeBatteryHub);
        //when
        bikeRepository.save(bike);
        //then
        Assertions.assertFalse(bikeRepository.findBySerialNumber(bikeSerialNumber).isEmpty());
    }
}