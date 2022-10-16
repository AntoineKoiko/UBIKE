/**
 *
 */
package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.request.BikeLeaseRequest;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "bikeAssembler")
public class BikeAssembler {


	public LeaseDto toDto(BikeLeaseRequest request) {
		return new LeaseDto(
				FieldValidationUtil.validateNotEmptyNotNullString(request.getStationName(), "stationName"),
				FieldValidationUtil.validateNotNullInteger(request.getBikePosition(), "bikePosition"),
				FieldValidationUtil.validateNotEmptyNotNullString(request.getActivationCode(), "activationCode"));
	}
}
