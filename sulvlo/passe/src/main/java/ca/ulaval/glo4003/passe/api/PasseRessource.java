package ca.ulaval.glo4003.passe.api;

import ca.ulaval.glo4003.common.domain.util.ObjectJSON;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.domain.Passe;
import ca.ulaval.glo4003.passe.service.PasseService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/passe")
@Component(uniqueName = "passeRessource")
public class PasseRessource {

    private final PasseService passeService;

    public PasseRessource(@Autowired(uniqueName = "passeService") PasseService passeService) {
        this.passeService = passeService;
    }

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUserPasses(@Context HttpHeaders httpheaders) {
        String userID = httpheaders.getHeaderString("USER_ID");
        List<Passe> passes = passeService.findUserPasse(userID);

        return Response.ok(ObjectJSON.toString(passes)).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPasse(@PathParam("id") String passeId) {
        Passe passe = passeService.findPasse(passeId);
        
        return Response.ok(ObjectJSON.toString(passe)).build();
    }
}
