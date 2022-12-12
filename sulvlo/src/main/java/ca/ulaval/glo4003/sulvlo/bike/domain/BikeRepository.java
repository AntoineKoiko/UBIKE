package ca.ulaval.glo4003.sulvlo.bike.domain;

import java.util.Optional;

public interface BikeRepository {
    Optional<Bike> findBySerialNumber(String serialNumber);

    void save(Bike bikeInfraDto);
}
