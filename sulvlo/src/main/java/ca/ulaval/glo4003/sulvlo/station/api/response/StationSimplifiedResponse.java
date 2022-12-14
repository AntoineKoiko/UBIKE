package ca.ulaval.glo4003.sulvlo.station.api.response;

public class StationSimplifiedResponse {
    private String stationNumber;
    private String stationName;

    public String getStationNumber() {
        return stationNumber;
    }

    public void setStationNumber(String stationNumber) {
        this.stationNumber = stationNumber;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
}
