package ca.ulaval.glo4003.sulvlo.user.api.assembler;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.user.api.request.MoveBachBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBatchBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.response.BikeLeaseResponse;
import ca.ulaval.glo4003.sulvlo.user.service.dto.MoveBatchBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBatchBikeDto;

import java.security.InvalidParameterException;
import java.util.List;

@Component(uniqueName = "techMaintenanceAssembler")
public class TechMaintenanceAssembler {

    public MoveBatchBikeDto toDto(MoveBachBikeRequest moveBachBikeRequest) {
        return new MoveBatchBikeDto(moveBachBikeRequest.getBikeLocationNumbers(), moveBachBikeRequest.getStationName());
    }

    public List<BikeLeaseResponse> toResponse(List<String> bikeSerialNumbers) {
        return bikeSerialNumbers.stream()
                .map(bikeSerialNumber -> {
                    BikeLeaseResponse bikeLeaseResponse = new BikeLeaseResponse();
                    bikeLeaseResponse.setBikeSerialNumber(bikeSerialNumber);
                    return bikeLeaseResponse;
                }).toList();
    }


    public ReturnBatchBikeDto toDto(ReturnBatchBikeRequest returnBatchBikeRequest) {
        if (returnBatchBikeRequest.getLocationNumberByBikeSerialNumbers().isEmpty()) {
            throw new InvalidParameterException("Must specify bikes to return");
        }

        return new ReturnBatchBikeDto(returnBatchBikeRequest.getLocationNumberByBikeSerialNumbers(), returnBatchBikeRequest.getToStationName());
    }
}
