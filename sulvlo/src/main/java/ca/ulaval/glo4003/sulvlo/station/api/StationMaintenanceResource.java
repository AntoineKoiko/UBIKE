package ca.ulaval.glo4003.sulvlo.station.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.station.api.request.MarkStationRequest;
import ca.ulaval.glo4003.sulvlo.station.service.MaintenanceService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static ca.ulaval.glo4003.sulvlo.account.api.AccountResource.ACCOUNT_ID_HEADER;

@Path("/api/station")
@Register
@Component(uniqueName = "stationMaintenanceResource")
public class StationMaintenanceResource {
    private final MaintenanceService maintenanceService;

    public StationMaintenanceResource(@Autowired(uniqueName = "maintenanceService") MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @POST
    @Path("/mark:repair")
    @Produces(MediaType.APPLICATION_JSON)
    public Response markNeedRepair(MarkStationRequest markStationRequest) {
        maintenanceService.markNeedRepair(markStationRequest.getStationName());
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @POST
    @Path("/mark:ok")
    @Produces(MediaType.APPLICATION_JSON)
    public Response markForRepair(@Context HttpHeaders httpheaders, MarkStationRequest markStationRequest) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        maintenanceService.markOk(markStationRequest.getStationName(), new Idul(accountId));
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
