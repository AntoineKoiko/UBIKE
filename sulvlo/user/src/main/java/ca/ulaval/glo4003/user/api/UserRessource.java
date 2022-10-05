package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.service.UserService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/user")
@Register
@Component(uniqueName = "userRessource")
public class UserRessource {

	private final UserService userService;
	private final UserAssembler userAssembler;

	public UserRessource(@Autowired(uniqueName = "userService") UserService userService,
	                     @Autowired(uniqueName = "userAssembler") UserAssembler userAssembler) {
		this.userService = userService;
		this.userAssembler = userAssembler;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createUser(UserCreationRequest userCreationRequest) {
		userService.createUser(userAssembler.toDto(userCreationRequest));
		//TODO: retourner un JSON du user avec son age
		return Response.ok().build();
	}

	@POST
	@Path("/login")
	@Produces(MediaType.APPLICATION_JSON)
	public Response loginUser(UserLoginRequest userLoginRequest) {
		//TODO: crypter les mdp et userName
		String token = userService.loginUser(userAssembler.toDto(userLoginRequest));
		//TODO: retourner un JSON du user avec le token du user avec son age
		return Response.ok(token).build();
	}

}
