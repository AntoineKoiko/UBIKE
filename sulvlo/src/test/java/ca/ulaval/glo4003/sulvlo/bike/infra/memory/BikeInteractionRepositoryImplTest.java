package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteraction;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteractionRepository;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripDtoDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class BikeInteractionRepositorySmokeTest {
    private BikeInteractionRepository bikeInteractionRepository;

    @BeforeEach
    void setup() {
        TripDtoDao tripDtoDao = new TripDtoDaoImpl(new ArrayList<>());
        BikeInteractionMemoryAssembler bikeInteractionMemoryAssembler = new BikeInteractionMemoryAssembler();
        bikeInteractionRepository = new BikeInteractionRepositoryImpl(tripDtoDao, bikeInteractionMemoryAssembler);
    }

    @Test
    void givenNotExistingBikeSerialNumber_whenFindByBikeSerialNumber_thenEmptyBikeInteractionList() {
        //given
        String bikeSerialNumber = "1234";
        //when
        List<BikeInteraction> bikeInteractions =
                bikeInteractionRepository.findByBikeSerialNumber(bikeSerialNumber);
        //then
        Assertions.assertEquals(0, bikeInteractions.size());
    }

}