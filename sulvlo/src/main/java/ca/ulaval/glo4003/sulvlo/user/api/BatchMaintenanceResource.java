package ca.ulaval.glo4003.sulvlo.user.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.user.api.assembler.TechMaintenanceAssembler;
import ca.ulaval.glo4003.sulvlo.user.api.request.MoveBachBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBatchBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.service.TechMaintenanceService;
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

    public BatchMaintenanceResource(@Autowired(uniqueName = "techMaintenanceService") TechMaintenanceService techMaintenanceService,
                                    @Autowired(uniqueName = "techMaintenanceAssembler") TechMaintenanceAssembler techMaintenanceAssembler) {
        this.techMaintenanceService = techMaintenanceService;
        this.techMaintenanceAssembler = techMaintenanceAssembler;
    }

    @POST
    @Path("/bikes:remove")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response removeBatchBike(@Context HttpHeaders httpheaders, MoveBachBikeRequest moveBachBikeRequest) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        List<String> bikeSerialNumbers = techMaintenanceService.removeBatchBikeFromStation(techMaintenanceAssembler.toDto(moveBachBikeRequest), new Idul(accountId));
        return Response.ok(techMaintenanceAssembler.toResponse(bikeSerialNumbers)).build();
    }

    @POST
    @Path("/bikes:add")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response addBatchBike(@Context HttpHeaders httpheaders, ReturnBatchBikeRequest returnBatchBikeRequest) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        techMaintenanceService.addBatchBikeToStation(techMaintenanceAssembler.toDto(returnBatchBikeRequest), new Idul(accountId));
        return Response.status(Response.Status.NO_CONTENT).build();
    }

}
