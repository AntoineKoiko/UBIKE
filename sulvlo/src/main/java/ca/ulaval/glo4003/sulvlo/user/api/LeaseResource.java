package ca.ulaval.glo4003.sulvlo.user.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.api.assembler.LeaseAssembler;
import ca.ulaval.glo4003.sulvlo.user.api.request.LeaseRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import ca.ulaval.glo4003.sulvlo.user.service.UserLeaseService;
import ca.ulaval.glo4003.sulvlo.user.service.dto.LeaseBikeDto;
import jakarta.validation.Valid;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api/user")
@Register
@Component(uniqueName = "leaseResource")
public class LeaseResource {
	private final UserLeaseService userLeaseService;
	private final LeaseAssembler leaseAssembler;

	public LeaseResource(@Autowired(uniqueName = "userLeaseService") UserLeaseService userLeaseService,
	                     @Autowired(uniqueName = "leaseAssembler") LeaseAssembler leaseAssembler) {
		this.userLeaseService = userLeaseService;
		this.leaseAssembler = leaseAssembler;
	}

	@GET
	@Path("/lease:authorize")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response generateActivationCode(@Context HttpHeaders httpheaders)
			throws LeaseException, InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		userLeaseService.authorizeTravels(new AccountId(accountId));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/bike:lease")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response leaseBikeAtStation(@Context HttpHeaders httpheaders, @Valid LeaseRequest leaseRequest)
			throws TripException, BikeLocationException, LeaseException, StationModeException,
			       StationRackException, BikeBatteryException, InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		LeaseBikeDto leaseDto = leaseAssembler.toDto(leaseRequest);
		String bikeSerialNumber = userLeaseService.leaseBike(new AccountId(accountId), leaseDto);
		return Response.ok(leaseAssembler.toResponse(bikeSerialNumber)).build();
	}

	@POST
	@Path("/bike:return")
	@Produces(MediaType.APPLICATION_JSON)
	public Response returnBikeAtStation(@Valid ReturnBikeRequest returnBikeRequest)
			throws BikeLocationException, NoPaymentInfoFound, AccountException, StationRackException,
			       StationModeException, InvalidCreditCardException {
		userLeaseService.returnBike(leaseAssembler.toDto(returnBikeRequest));
		return Response.status(Response.Status.NO_CONTENT).build();
	}
}
