package ca.ulaval.glo4003.sulvlo.station.infra.memory;

import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeLocation;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.station.infra.BikeLocationInfraDto;
import ca.ulaval.glo4003.sulvlo.station.infra.BikeRackInfraDto;
import ca.ulaval.glo4003.sulvlo.station.infra.StationDtoDao;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StationRepositoryImpl implements StationRepository {
    private final StationDtoDao stationDtoDao;
    private final BikeRepositoryImpl bikeRepository;
    private final StationMemoryFactory stationMemoryFactory;
    private final StationMemoryAssembler stationMemoryAssembler;

    public StationRepositoryImpl(StationDtoDao stationDtoDao,
                                 BikeRepositoryImpl bikeRepository,
                                 StationMemoryFactory stationMemoryFactory,
                                 StationMemoryAssembler stationMemoryAssembler) {
        this.stationDtoDao = stationDtoDao;
        this.bikeRepository = bikeRepository;
        this.stationMemoryFactory = stationMemoryFactory;
        this.stationMemoryAssembler = stationMemoryAssembler;
    }

    @Override
    public Optional<Station> findByStationName(String stationName) {
        Optional<StationInfraDto> stationInfraDto = stationDtoDao.findByStationName(stationName);

        Optional<Set<BikeLocation>> bikeLocations = stationInfraDto
                .map(StationInfraDto::bikeRackInfraDto)
                .map(BikeRackInfraDto::bikeLocationInfraDtos)
                .map(this::getBikeRack);

        return stationMemoryFactory.createStation(stationInfraDto, bikeLocations);
    }

    @Override
    public List<Station> findAll() {
        return stationDtoDao.findAll().stream()
                .map(stationInfraDto -> findByStationNumber(stationInfraDto.stationNumber()))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Station> findByStationNumber(String stationNumber) {
        Optional<StationInfraDto> stationInfraDto = stationDtoDao.findByStationNumber(stationNumber);

        Optional<Set<BikeLocation>> bikeLocations = stationInfraDto
                .map(StationInfraDto::bikeRackInfraDto)
                .map(BikeRackInfraDto::bikeLocationInfraDtos)
                .map(this::getBikeRack);

        return stationMemoryFactory.createStation(stationInfraDto, bikeLocations);
    }

    private Set<BikeLocation> getBikeRack(Set<BikeLocationInfraDto> bikeLocationInfraDtos) {
        return bikeLocationInfraDtos.stream()
                .map(dto -> stationMemoryAssembler.fromDto(dto, dto.bikeSerialNumber()
                        .map(bikeRepository::findBySerialNumber)
                        .filter(Optional::isPresent)
                        .map(Optional::get))
                )
                .collect(Collectors.toSet());
    }

    @Override
    public void update(Station station) {
        BikeRackInfraDto bikeRackInfraDto = stationMemoryAssembler.toDto(station);
        StationInfraDto stationInfraDto = stationMemoryAssembler.toDto(station, bikeRackInfraDto);

        stationDtoDao.update(stationInfraDto);
    }

    @Override
    public void save(Station station) {
        BikeRackInfraDto bikeRackInfraDto = stationMemoryAssembler.toDto(station);
        station.getBikeRack().getBikeLocations().stream()
                .map(BikeLocation::getBike).filter(Optional::isPresent).map(Optional::get)
                .forEach(bikeRepository::save);
        StationInfraDto stationInfraDto = stationMemoryAssembler.toDto(station, bikeRackInfraDto);
        stationDtoDao.save(stationInfraDto);
    }
}
