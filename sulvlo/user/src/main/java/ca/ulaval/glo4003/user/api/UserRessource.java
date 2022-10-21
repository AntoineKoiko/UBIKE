package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;
import ca.ulaval.glo4003.user.service.dto.UserLoginDto;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/user")
@Register
@Component(uniqueName = "userRessource")
public class UserRessource {

	//TODO trouver un moyen de ne pas dupliquer la logique de récupération du userId dans toute les ressources
	private static final String USER_ID_HEADER = "USER_ID";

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
		User user = userService.createUser(userAssembler.toDto(userCreationRequest));

		return Response.ok(userAssembler.toUserInfoResponse(user)).build();
	}

	@POST
	@Path("/login")
	@Produces(MediaType.APPLICATION_JSON)
	public Response loginUser(UserLoginRequest userLoginRequest) {
		UserLoginDto userLoginDto = userAssembler.toDto(userLoginRequest);
		String token = userService.loginUser(userLoginDto);
		User user = userService.findUserByEmail(userLoginDto.getEmail());

		return Response.ok(userAssembler.toLoginResponse(user, token)).build();
	}

	@GET
	@Path("/info")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getUserInfo(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);

		User user = userService.findUserByIdul(new Idul(userID));
		return Response.ok(userAssembler.toUserInfoResponse(user)).build();
	}

}
