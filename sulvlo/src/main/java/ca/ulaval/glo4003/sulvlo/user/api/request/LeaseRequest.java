package ca.ulaval.glo4003.sulvlo.user.api.request;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LeaseRequest {
    @NotEmpty
    private String stationName;
    @NotNull
    @Positive
    private Integer locationNumber;
    @NotEmpty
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
