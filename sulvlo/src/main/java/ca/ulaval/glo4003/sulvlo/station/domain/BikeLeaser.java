package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.user.domain.BikeLeaseDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;

public interface BikeLeaser extends BikeReturner {
    String leaseBike(BikeLeaseDepot bikeLeaseDepot, LeaseUserBikeDto leaseUserBikeDto);

}
