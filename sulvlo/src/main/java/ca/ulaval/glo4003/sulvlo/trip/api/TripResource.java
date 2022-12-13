package ca.ulaval.glo4003.sulvlo.trip.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.trip.service.HistoryService;
import ca.ulaval.glo4003.sulvlo.trip.service.HistoryStatsDto;
import ca.ulaval.glo4003.sulvlo.trip.service.TripDto;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api/trips")
@Component(uniqueName = "tripResource")
@Register
public class TripResource {
    private final HistoryService historyService;
    private final TripAssembler tripAssembler;

    public TripResource(@Autowired(uniqueName = "historyService") HistoryService historyService,
                        @Autowired(uniqueName = "tripAssembler") TripAssembler tripAssembler) {
        this.historyService = historyService;
        this.tripAssembler = tripAssembler;
    }

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response fetchAllTrips(@Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        List<String> tripNumbers = historyService.fetchAllTripNumbers(new Idul(accountId));
        return Response.ok(tripAssembler.toResponse(tripNumbers)).build();
    }

    @GET
    @Path("/{tripNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response fetchTripDetails(@Context HttpHeaders httpheaders,
                                     @PathParam("tripNumber") String tripNumber) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        TripDto tripDto = historyService.fetchTripDetails(new Idul(accountId), tripNumber);
        return Response.ok(tripAssembler.toResponse(tripDto)).build();
    }

    @GET
    @Path("/stats")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response fetchHistoryStats(@Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        HistoryStatsDto historyStatsDto = historyService.computeHistoryStats(new Idul(accountId));
        return Response.ok(tripAssembler.toResponse(historyStatsDto)).build();
    }
}
