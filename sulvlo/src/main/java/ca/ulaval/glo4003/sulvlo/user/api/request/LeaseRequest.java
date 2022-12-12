package ca.ulaval.glo4003.sulvlo.user.api.request;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LeaseRequest {

    private String stationName;

    private Integer locationNumber;

    private String leaseTokenNumber;

    @NotEmpty
    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    @NotNull
    @Positive
    public Integer getLocationNumber() {
        return locationNumber;
    }

    public void setLocationNumber(Integer locationNumber) {
        this.locationNumber = locationNumber;
    }

    @NotEmpty
    public String getLeaseTokenNumber() {
        return leaseTokenNumber;
    }

    public void setLeaseTokenNumber(String leaseTokenNumber) {
        this.leaseTokenNumber = leaseTokenNumber;
    }
}
