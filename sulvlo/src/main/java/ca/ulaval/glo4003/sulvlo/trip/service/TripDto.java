package ca.ulaval.glo4003.sulvlo.trip.service;


import java.time.LocalDateTime;

public record TripDto(String fromStationName, LocalDateTime start,
                      String toStationName, LocalDateTime end, Long minutesSpent) {
}
