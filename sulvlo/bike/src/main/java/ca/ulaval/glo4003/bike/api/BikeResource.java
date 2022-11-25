package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.assembler.BikeAssembler;
import ca.ulaval.glo4003.bike.api.request.MoveBikeRequest;
import ca.ulaval.glo4003.bike.service.ActivationService;
import ca.ulaval.glo4003.bike.service.BikeLeaseService;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.service.UserService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/bikes")
@Register
@Component(uniqueName = "bikeResource")
public class BikeResource {
	private static final String USER_ID_HEADER = "USER_ID";
	private final ActivationService activationService;
	private final BikeAssembler bikeAssembler;
	private final BikeLeaseService bikeLeaseService;
	private final UserService userService;


	public BikeResource(@Autowired(uniqueName = "activationService") ActivationService activationService,
	                    @Autowired(uniqueName = "bikeAssembler") BikeAssembler bikeAssembler,
	                    @Autowired(uniqueName = "bikeLeaseService") BikeLeaseService bikeLeaseService,
	                    @Autowired(uniqueName = "userService") UserService userService) {
		this.activationService = activationService;
		this.bikeAssembler = bikeAssembler;
		this.bikeLeaseService = bikeLeaseService;
		this.userService = userService;
	}

	@GET
	@Path("/authorize")
	@Produces(MediaType.APPLICATION_JSON)
	public Response generateActivationCode(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		activationService.authorizeTravels(new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/lease")
	@Produces(MediaType.APPLICATION_JSON)
	public Response leaseBikeAtStation(@Context HttpHeaders httpheaders,
	                                   @QueryParam("stationName") String stationName,
	                                   @QueryParam("bikePosition") String locationNumber,
	                                   @QueryParam("activationCode") String activationCode) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		LeaseDto leaseDto = bikeAssembler.toDto(stationName, locationNumber, activationCode);
		bikeLeaseService.leaseBikeAtStation(leaseDto, new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/return")
	@Produces(MediaType.APPLICATION_JSON)
	public Response returnBikeAtStation(@Context HttpHeaders httpheaders,
	                                    @QueryParam("stationName") String stationName,
	                                    @QueryParam("bikePosition") String locationNumber) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		bikeLeaseService.returnBikeAtStation(bikeAssembler.toDto(stationName, locationNumber), new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/move")
	@Produces(MediaType.APPLICATION_JSON)
	public Response moveBikesAtStation(@Context HttpHeaders httpheaders,
	                                   @QueryParam("stationName") String stationName,
	                                   @QueryParam("bikePosition") String locationNumber,
	                                   @QueryParam("activationCode") String activationCode,
	                                   MoveBikeRequest moveBikeRequest) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		Idul technicianIDul = new Idul(userID);

		if (!userService.isTechnician(technicianIDul)) {
			return Response.status(Response.Status.FORBIDDEN).build();
		}
		bikeAssembler.toDto(moveBikeRequest.getStationName(), moveBikeRequest.getLocationNumbers());
		bikeLeaseService.moveBikeAtStation();

		/*
		LeaseDto leaseDto = bikeAssembler.toDto(stationName, locationNumber, activationCode);
		bikeLeaseService.leaseBikeAtStation(leaseDto, new Idul(userID));*/
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	/*@POST
	@Path("/return/batch")
	@Produces(MediaType.APPLICATION_JSON)
	public Response returnBikeAtStation(@Context HttpHeaders httpheaders,
	                                    @QueryParam("stationName") String stationName,
	                                    @QueryParam("bikePosition") String locationNumber) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		bikeLeaseService.returnBikeAtStation(bikeAssembler.toDto(stationName, locationNumber), new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}*/
}
