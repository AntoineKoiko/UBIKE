package ca.ulaval.glo4003.sulvlo.user.api.assembler;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.user.api.request.LeaseRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.response.BikeLeaseResponse;
import ca.ulaval.glo4003.sulvlo.user.service.dto.LeaseBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBikeDto;

@Component(uniqueName = "leaseAssembler")
public class LeaseAssembler {
    public LeaseBikeDto toDto(LeaseRequest leaseRequest) {
        return new LeaseBikeDto(leaseRequest.getLeaseTokenNumber(), leaseRequest.getStationName(), leaseRequest.getLocationNumber());
    }

    public ReturnBikeDto toDto(ReturnBikeRequest returnBikeRequest) {
        return new ReturnBikeDto(
                FieldValidationUtil.validateNotEmptyNotNullString(returnBikeRequest.getBikeSerialNumber(), "bikeSerialNumber"),
                FieldValidationUtil.validateNotEmptyNotNullString(returnBikeRequest.getStationName(), "stationName"),
                FieldValidationUtil.validateNotNullInteger(returnBikeRequest.getLocationNumber(), "locationNumber"));
    }

    public BikeLeaseResponse toResponse(String bikeSerialNumber) {
        BikeLeaseResponse bikeLeaseResponse = new BikeLeaseResponse();
        bikeLeaseResponse.setBikeSerialNumber(bikeSerialNumber);
        return bikeLeaseResponse;
    }
}
