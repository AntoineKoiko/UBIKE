package ca.ulaval.glo4003.sulvlo.station.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.infra.StationDtoDao;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "stationDtoDao")
public class StationDtoDaoImpl implements StationDtoDao {
    private final List<StationInfraDto> stationInfraDtos;

    public StationDtoDaoImpl(@Autowired(uniqueName = "stationInfraDtos") List<StationInfraDto> stationInfraDtos) {
        this.stationInfraDtos = stationInfraDtos;
    }

    @Override
    public Optional<StationInfraDto> findByStationName(String stationName) {
        return stationInfraDtos.stream()
                .filter(stationInfraDto -> stationInfraDto.name().equalsIgnoreCase(stationName))
                .findFirst();
    }

    @Override
    public void update(StationInfraDto stationInfraDto) {
        Optional<StationInfraDto> valueToUpdate = findByStationName(stationInfraDto.name());
        valueToUpdate.ifPresent(stationInfraDtos::remove);
        stationInfraDtos.add(stationInfraDto);
    }

    @Override
    public void save(StationInfraDto stationInfraDto) {
        stationInfraDtos.add(stationInfraDto);
    }

    @Override
    public Optional<StationInfraDto> findByStationNumber(String stationNumber) {
        return stationInfraDtos.stream()
                .filter(stationInfraDto -> stationInfraDto.stationNumber().equalsIgnoreCase(stationNumber))
                .findFirst();
    }

    @Override
    public List<StationInfraDto> findAll() {
        return stationInfraDtos;
    }
}
