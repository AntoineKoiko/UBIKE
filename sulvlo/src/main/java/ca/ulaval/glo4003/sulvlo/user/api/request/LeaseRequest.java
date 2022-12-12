package ca.ulaval.glo4003.sulvlo.user.api.request;


public class LeaseRequest {

    private String stationName;

    private Integer locationNumber;

    private String leaseTokenNumber;

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public Integer getLocationNumber() {
        return locationNumber;
    }

    public void setLocationNumber(Integer locationNumber) {
        this.locationNumber = locationNumber;
    }

    public String getLeaseTokenNumber() {
        return leaseTokenNumber;
    }

    public void setLeaseTokenNumber(String leaseTokenNumber) {
        this.leaseTokenNumber = leaseTokenNumber;
    }
}
