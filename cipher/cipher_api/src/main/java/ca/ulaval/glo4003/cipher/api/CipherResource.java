package ca.ulaval.glo4003.cipher.api;

import ca.ulaval.glo4003.cipher.api.request.CipherRequest;
import ca.ulaval.glo4003.cipher.api.request.DeCipherRequest;
import ca.ulaval.glo4003.cipher.api.response.CipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.DeCipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.KeyResponse;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.core.domain.CipherEntity;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/cipher")
public class CipherResource {
	private final CipherKeyService cipherKeyService;

	public CipherResource(CipherKeyService cipherKeyService) {
		this.cipherKeyService = cipherKeyService;
	}

	@GET
	@Path("/create/AES")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createKeyAES(@Context HttpHeaders httpheaders) {
		String key = cipherKeyService.createKey(httpheaders.getRequestHeaders());
		KeyResponse keyResponse = new KeyResponse();
		keyResponse.setKey(key);
		return Response.ok(keyResponse).build();
	}

	@GET
	@Path("/help/cipher/AES")
	@Produces(MediaType.APPLICATION_JSON)
	public Response helpCipherValue(CipherRequest cipherRequest) {
		CipherEntity cipherEntity =
				cipherKeyService.createCipherEntityWithTempOwner(cipherRequest.getKey());
		CipherValueResponse cipherValueResponse = new CipherValueResponse();
		cipherValueResponse.setCipherValue(cipherEntity.cipher(cipherRequest.getValueToCipher()));
		return Response.ok(cipherValueResponse).build();
	}

	@GET
	@Path("/help/decipher/AES")
	@Produces(MediaType.APPLICATION_JSON)
	public Response helpDeCipherValue(DeCipherRequest deCipherRequest) {
		CipherEntity cipherEntity =
				cipherKeyService.createCipherEntityWithTempOwner(deCipherRequest.getKey());
		DeCipherValueResponse deCipherValueResponse = new DeCipherValueResponse();
		deCipherValueResponse.setDeCipherValue(cipherEntity.deCipher(deCipherRequest.getValueToDeCipher()));
		return Response.ok(deCipherValueResponse).build();
	}

}
