package ca.ulaval.glo4003.sulvlo.trip.domain;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class Trip {

    private final String fromStationName;
    private final LocalDateTime start;
    private final String bikeSerialNumber;
    private final Reason reason;
    private final String tripNumber;
    private Optional<String> toStationName;
    private Optional<LocalDateTime> end;

    public Trip(String fromStationName, LocalDateTime start, String bikeSerialNumber, Optional<String> toStationName,
                Optional<LocalDateTime> end, Reason reason, String tripNumber) {
        this.fromStationName = fromStationName;
        this.start = start;
        this.bikeSerialNumber = bikeSerialNumber;
        this.toStationName = toStationName;
        this.end = end;
        this.reason = reason;
        this.tripNumber = tripNumber;
    }

    public Trip(String fromStationName, LocalDateTime start, String bikeSerialNumber, Reason reason,
                String tripNumber) {
        this.fromStationName = fromStationName;
        this.start = start;
        this.bikeSerialNumber = bikeSerialNumber;
        end = Optional.empty();
        toStationName = Optional.empty();
        this.reason = reason;
        this.tripNumber = tripNumber;
    }

    public String getFromStationName() {
        return fromStationName;
    }

    public Optional<String> getToStationName() {
        return toStationName;
    }

    public void endNowAtStation(String toStationName) {
        this.end = Optional.of(LocalDateTime.now());
        this.toStationName = Optional.of(toStationName);
    }

    public String getBikeSerialNumber() {
        return bikeSerialNumber;
    }

    public Long computeTimeMinutes() {
        return end.map(value -> ChronoUnit.MINUTES.between(start, value)).orElse(null);
    }

    public Long computeTimeSecondes() {
        return end.map(value -> ChronoUnit.SECONDS.between(start, value)).orElse(null);
    }

    public boolean isDuplicate(Trip trip) {
        return this.hasBikeSerialNumber(trip.bikeSerialNumber)
                && fromStationName.equalsIgnoreCase(trip.fromStationName)
                && trip.end.isEmpty()
                && end.isEmpty();
    }

    public boolean hasBikeSerialNumber(String bikeSerialNumber) {
        return this.bikeSerialNumber.equalsIgnoreCase(bikeSerialNumber);
    }

    public LocalDateTime getStart() {
        return start;
    }

    public Reason getReason() {
        return reason;
    }

    public Optional<LocalDateTime> getEnd() {
        return end;
    }

    public String getTripNumber() {
        return tripNumber;
    }

    public boolean hasEnded() {
        return end.isPresent() && toStationName.isPresent();
    }

    public boolean isLease() {
        return reason.equals(Reason.LEASE);
    }
}
