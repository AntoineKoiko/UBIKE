package ca.ulaval.glo4003.sulvlo.user.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.api.assembler.TechMaintenanceAssembler;
import ca.ulaval.glo4003.sulvlo.user.api.request.MoveBachBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBatchBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.service.TechMaintenanceService;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api/user")
@Register
@Component(uniqueName = "batchMaintenanceResource")
public class BatchMaintenanceResource {
	private final TechMaintenanceService techMaintenanceService;
	private final TechMaintenanceAssembler techMaintenanceAssembler;

	public BatchMaintenanceResource(
			@Autowired(uniqueName = "techMaintenanceService") TechMaintenanceService techMaintenanceService,
			@Autowired(uniqueName = "techMaintenanceAssembler") TechMaintenanceAssembler techMaintenanceAssembler) {
		this.techMaintenanceService = techMaintenanceService;
		this.techMaintenanceAssembler = techMaintenanceAssembler;
	}

	@POST
	@Path("/bikes:remove")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response removeBatchBike(@Context HttpHeaders httpheaders, @Valid MoveBachBikeRequest moveBachBikeRequest)
			throws TripException, BikeLocationException, StationRackException, BikeBatteryException,
			       InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		List<String> bikeSerialNumbers =
				techMaintenanceService.removeBatchBikeFromStation(techMaintenanceAssembler.toDto(moveBachBikeRequest),
						new AccountId(accountId));
		return Response.ok(techMaintenanceAssembler.toResponse(bikeSerialNumbers)).build();
	}

	@POST
	@Path("/bikes:add")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response addBatchBike(@Context HttpHeaders httpheaders,
	                             @Valid ReturnBatchBikeRequest returnBatchBikeRequest)
			throws BikeLocationException, NoPaymentInfoFound, StationRackException,
			       StationModeException, InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		techMaintenanceService.addBatchBikeToStation(techMaintenanceAssembler.toDto(returnBatchBikeRequest),
				new AccountId(accountId));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

}
