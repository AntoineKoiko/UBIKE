package ca.ulaval.glo4003.app.api;

import ca.ulaval.glo4003.health.api.HealthStatusAssembler;
import ca.ulaval.glo4003.user.api.UserAssembler;
import com.google.common.collect.Lists;

import java.util.List;

public class AssemblerFactory {

	public List<Object> createAssembler() {
		return Lists.newArrayList(new HealthStatusAssembler(), new UserAssembler());
	}
}
