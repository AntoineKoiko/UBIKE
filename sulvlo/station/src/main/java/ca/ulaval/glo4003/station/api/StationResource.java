package ca.ulaval.glo4003.station.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.service.StationLeaseService;
import ca.ulaval.glo4003.station.service.dto.LeaseDto;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/stations")
@Register
@Component(uniqueName = "stationResource")
public class StationResource {
	private static final String USER_ID_HEADER = "USER_ID";

	private final StationAssembler stationAssembler;
	private final StationLeaseService stationLeaseService;

	public StationResource(@Autowired(uniqueName = "stationAssembler") StationAssembler stationAssembler,
	                       @Autowired(uniqueName = "stationLeaseService") StationLeaseService stationLeaseService) {
		this.stationAssembler = stationAssembler;
		this.stationLeaseService = stationLeaseService;
	}

	@POST
	@Path("/{stationName}/lease")
	@Produces(MediaType.APPLICATION_JSON)
	public Response leaseBikeAtStation(@Context HttpHeaders httpheaders,
	                                   @PathParam("stationName") String stationName,
	                                   @QueryParam("bikePosition") String locationNumber,
	                                   @QueryParam("activationCode") String activationCode) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		LeaseDto leaseDto = stationAssembler.toDto(stationName, locationNumber, activationCode);
		String bikeUnlockCode = stationLeaseService.leaseAt(leaseDto, new Idul(userID));
		return Response.ok(bikeUnlockCode).build();
	}

}
