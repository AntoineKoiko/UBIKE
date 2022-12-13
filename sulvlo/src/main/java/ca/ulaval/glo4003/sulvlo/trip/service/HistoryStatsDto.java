package ca.ulaval.glo4003.sulvlo.trip.service;

public record HistoryStatsDto(long totalTripTime, double averageTripTime, long numberOfTrips, String favoriteStation) {
}
