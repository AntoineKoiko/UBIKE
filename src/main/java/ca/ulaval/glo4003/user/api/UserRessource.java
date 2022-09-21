package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.auth.service.AuthService;
import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Optional;

@Path("/api/user")
public class UserRessource {

	private final UserService userService;
	private final UserAssembler userAssembler;

	@Inject
	public UserRessource(UserService userService, UserAssembler userAssembler) {
		this.userService = userService;
		this.userAssembler = userAssembler;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createUser(UserCreationRequest userCreationRequest) throws InvalidParameterErrorException {
		userService.createUser(userAssembler.toDto(userCreationRequest));
		return Response.ok().build();
	}

	@POST
	@Path("/connect")
	@Produces(MediaType.APPLICATION_JSON)
	public Response loginUser(UserLoginRequest userLoginRequest) throws InvalidParameterErrorException {
		String token = userService.loginUser(userAssembler.toDto(userLoginRequest));
		return Response.ok(token).build();
	}

}
