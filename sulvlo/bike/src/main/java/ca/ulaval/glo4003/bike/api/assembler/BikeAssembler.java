/**
 *
 */
package ca.ulaval.glo4003.bike.api.assembler;

import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.bike.service.dto.MoveBikeDto;
import ca.ulaval.glo4003.bike.service.dto.ReturnDto;
import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.List;

@Component(uniqueName = "bikeAssembler")
public class BikeAssembler {

	public LeaseDto toDto(String stationName, String locationNumber, String activationCode) {
		Integer locationNumberInt = Integer.valueOf(locationNumber);
		return new LeaseDto(
				FieldValidationUtil.validateNotEmptyNotNullString(stationName, "stationName"),
				FieldValidationUtil.validateNotNullInteger(locationNumberInt, "bikePosition"),
				FieldValidationUtil.validateNotEmptyNotNullString(activationCode, "activationCode"));
	}

	public ReturnDto toDto(String stationName, String locationNumber) {
		Integer locationNumberInt = Integer.valueOf(locationNumber);
		return new ReturnDto(FieldValidationUtil.validateNotEmptyNotNullString(stationName, "stationName"),
				FieldValidationUtil.validateNotNullInteger(locationNumberInt, "bikePosition"));
	}

	public MoveBikeDto toDto(String stationName, List<Integer> emplacementLocation) {
		return new MoveBikeDto(stationName, emplacementLocation);
	}
}
