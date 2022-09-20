package ca.ulaval.glo4003.user.http;

import ca.ulaval.glo4003.common.dto.AppContextDto;
import ca.ulaval.glo4003.user.api.UserAssembler;
import ca.ulaval.glo4003.user.service.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class UserResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.user";


	public UserResourceConfig(ResourceConfig original, AppContextDto appContextDto) {
		super(original);
		this.packages(SRC_PACKAGE);
		this.registerUser(appContextDto);
		this.getResources();
	}

	public UserResourceConfig(AppContextDto appContextDto) {
		this.packages(SRC_PACKAGE);
		this.registerUser(appContextDto);
		this.getResources();
	}

	private void registerUser(AppContextDto appContextDto) {
		UserAssembler userAssembler = appContextDto.fetchContextSingleton(UserAssembler.class);
		UserService userService = appContextDto.fetchContextSingleton(UserService.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(userService).to(UserService.class);
			}
		});
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(userAssembler).to(UserAssembler.class);
			}
		});
	}
}
