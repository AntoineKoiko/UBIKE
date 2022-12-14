package ca.ulaval.glo4003.sulvlo.station.infra;

import java.util.Optional;

public record BikeLocationInfraDto(Integer number, Optional<String> bikeSerialNumber) {
}
