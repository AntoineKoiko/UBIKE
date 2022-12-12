package ca.ulaval.glo4003.sulvlo.app.station;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationFactory;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.station.infra.StationDtoDao;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;
import ca.ulaval.glo4003.sulvlo.station.infra.memory.StationMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.station.infra.memory.StationMemoryFactory;
import ca.ulaval.glo4003.sulvlo.station.infra.memory.StationRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.station.service.StationCreationDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@InjectionFactory
public class StationDataInjectionFactory {

    @Component(uniqueName = "stations")
    public List<Station> createStations(
            @Autowired(uniqueName = "stationFactory") StationFactory stationFactory,
            @Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper mapper) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("stations.json")) {
            StationCreationDto[] stationDto = mapper.readValue(in, StationCreationDto[].class);
            return Arrays.stream(stationDto).map(stationFactory::createBikePopulatedStation)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Component(uniqueName = "stationRepository")
    public StationRepository createStationRepository(@Autowired(uniqueName = "stationDtoDao") StationDtoDao stationDtoDao,
                                                     @Autowired(uniqueName = "bikeRepository") BikeRepositoryImpl bikeRepository,
                                                     @Autowired(uniqueName = "stationMemoryFactory") StationMemoryFactory stationMemoryFactory,
                                                     @Autowired(uniqueName = "stationMemoryAssembler") StationMemoryAssembler stationMemoryAssembler,
                                                     @Autowired(uniqueName = "stations") List<Station> stations) {
        StationRepository stationRepository = new StationRepositoryImpl(stationDtoDao, bikeRepository, stationMemoryFactory, stationMemoryAssembler);
        stations.forEach(stationRepository::save);
        return stationRepository;
    }

    @Component(uniqueName = "stationInfraDtos")
    public List<StationInfraDto> createStationInfraDtos() {
        return new ArrayList<>();
    }
}
