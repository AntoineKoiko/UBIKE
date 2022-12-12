package ca.ulaval.glo4003.sulvlo.bike.infra;

import java.util.Optional;

public interface BikeDao {
    Optional<BikeInfraDto> findBySerialNumber(String serialNumber);

    void save(BikeInfraDto bikeInfraDto);
}
