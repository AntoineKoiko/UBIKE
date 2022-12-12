package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeDao;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "bikeDao")
public class BikeDaoImpl implements BikeDao {
    private final List<BikeInfraDto> bikeInfraDtos;

    public BikeDaoImpl(@Autowired(uniqueName = "bikeInfraDtos") List<BikeInfraDto> bikeInfraDtos) {
        this.bikeInfraDtos = bikeInfraDtos;
    }

    @Override
    public Optional<BikeInfraDto> findBySerialNumber(String serialNumber) {
        return bikeInfraDtos.stream().filter(bikeInfraDto -> bikeInfraDto.bikeSerialNumber().equals(serialNumber)).findFirst();
    }

    @Override
    public void save(BikeInfraDto bikeInfraDto) {
        bikeInfraDtos.add(bikeInfraDto);
    }
}
