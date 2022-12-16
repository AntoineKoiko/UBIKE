package ca.ulaval.glo4003.sulvlo.trip.infra;

import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;

import java.time.LocalDateTime;
import java.util.Optional;

public record TripInfraDto(String accountUniqueId, String fromStationName, LocalDateTime start,
                           Optional<String> toStationName,
                           Optional<LocalDateTime> end,
                           String bikeSerialNumber, Reason reason, String tripNumber) {
}
