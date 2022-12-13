package ca.ulaval.glo4003.sulvlo.station.api.request;

import jakarta.validation.constraints.NotEmpty;

public class MarkStationRequest {

    private String stationName;

    @NotEmpty
    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
}
