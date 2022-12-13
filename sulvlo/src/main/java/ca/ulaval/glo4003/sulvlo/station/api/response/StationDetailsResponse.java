package ca.ulaval.glo4003.sulvlo.station.api.response;

public class StationDetailsResponse {
    private String stationNumber;
    private String name;
    private String stationMode;
    private String location;

    public String getStationNumber() {
        return stationNumber;
    }

    public void setStationNumber(String stationNumber) {
        this.stationNumber = stationNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStationMode() {
        return stationMode;
    }

    public void setStationMode(String stationMode) {
        this.stationMode = stationMode;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
