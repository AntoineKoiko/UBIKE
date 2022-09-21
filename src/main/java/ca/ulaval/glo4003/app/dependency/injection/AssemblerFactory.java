package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.health.api.HealthStatusAssembler;
import ca.ulaval.glo4003.user.api.UserAssembler;
import com.google.common.collect.Lists;

import java.util.List;

public class AssemblerFactory {

	public List<Object> createAssemblers() {
		return Lists.newArrayList(new HealthStatusAssembler(), new UserAssembler(), new ErrorExceptionAssembler());
	}
}
