package ca.ulaval.glo4003.sulvlo.station.api.response;

public class BikeLocationResponse {
    private Integer position;
    private Boolean isAvailable;

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public Boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(Boolean available) {
        isAvailable = available;
    }
}
