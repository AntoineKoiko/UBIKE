package ca.ulaval.glo4003.sulvlo.trip.api.response;

import java.time.LocalDateTime;

public class TripDetailedResponse {
    private String fromStationName;
    private LocalDateTime start;
    private String toStationName;
    private LocalDateTime end;
    private Long minutesSpent;

    public String getFromStationName() {
        return fromStationName;
    }

    public void setFromStationName(String fromStationName) {
        this.fromStationName = fromStationName;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public String getToStationName() {
        return toStationName;
    }

    public void setToStationName(String toStationName) {
        this.toStationName = toStationName;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public void setEnd(LocalDateTime end) {
        this.end = end;
    }

    public Long getMinutesSpent() {
        return minutesSpent;
    }

    public void setMinutesSpent(Long minutesSpent) {
        this.minutesSpent = minutesSpent;
    }
}
