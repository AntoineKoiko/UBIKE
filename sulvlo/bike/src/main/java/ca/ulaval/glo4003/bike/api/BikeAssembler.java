/**
 *
 */
package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "bikeAssembler")
public class BikeAssembler {

	public LeaseDto toDto(String stationName, String locationNumber, String activationCode) {
		Integer locationNumberInt = Integer.valueOf(locationNumber);
		return new LeaseDto(
				FieldValidationUtil.validateNotEmptyNotNullString(stationName, "stationName"),
				FieldValidationUtil.validateNotNullInteger(locationNumberInt, "bikePosition"),
				FieldValidationUtil.validateNotEmptyNotNullString(activationCode, "activationCode"));
	}
}
