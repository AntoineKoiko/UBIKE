package ca.ulaval.glo4003.sulvlo.station.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.api.assembler.StationAssembler;
import ca.ulaval.glo4003.sulvlo.station.service.StationDetailsDto;
import ca.ulaval.glo4003.sulvlo.station.service.StationService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

@Path("/api/stations")
@Register
@Component(uniqueName = "stationDetailsResource")
public class StationDetailsResource {
    private final StationService stationService;
    private final StationAssembler stationAssembler;

    public StationDetailsResource(@Autowired(uniqueName = "stationService") StationService stationService,
                                  @Autowired(uniqueName = "stationAssembler") StationAssembler stationAssembler) {
        this.stationService = stationService;
        this.stationAssembler = stationAssembler;
    }

    @GET
    @Path("{stationNumber}/bikeRack")
    @Produces(MediaType.APPLICATION_JSON)
    public Response stationBikeRackDetails(@NotEmpty @PathParam("stationNumber") String stationNumber) {
        Map<Integer, Boolean> statusByPosition = stationService.fetchStationBikeRackDetails(stationNumber);
        return Response.ok(stationAssembler.toBikeLocationResponse(statusByPosition)).build();
    }

    @GET
    @Path("{stationNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response stationDetails(@NotEmpty @PathParam("stationNumber") String stationNumber) {
        StationDetailsDto stationDetailsDto = stationService.fetchStationDetails(stationNumber);
        return Response.ok(stationAssembler.toResponse(stationDetailsDto)).build();
    }

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response fetchAllStations() {
        Map<String, String> allStationNameByNumber = stationService.fetchAllStationNameByNumber();
        return Response.ok(stationAssembler.toStationSimplifiedResponse(allStationNameByNumber)).build();
    }
}
