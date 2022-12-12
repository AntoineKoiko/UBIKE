package ca.ulaval.glo4003.sulvlo.station.infra;

import java.util.Set;

public record BikeRackInfraDto(Set<BikeLocationInfraDto> bikeLocationInfraDtos) {
}
