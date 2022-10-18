/**
 *
 */
package ca.ulaval.glo4003.station.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.service.dto.LeaseDto;

@Component(uniqueName = "stationAssembler")
public class StationAssembler {

	public LeaseDto toDto(String stationName, String locationNumber, String activationCode) {
		Integer locationNumberInt = Integer.valueOf(locationNumber);
		return new LeaseDto(
				FieldValidationUtil.validateNotEmptyNotNullString(stationName, "stationName"),
				FieldValidationUtil.validateNotNullInteger(locationNumberInt, "bikePosition"),
				FieldValidationUtil.validateNotEmptyNotNullString(activationCode, "activationCode"));
	}
}
