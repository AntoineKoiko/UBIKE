package ca.ulaval.glo4003.cipher.api;

import ca.ulaval.glo4003.cipher.api.request.CipherRequest;
import ca.ulaval.glo4003.cipher.api.request.DeCipherRequest;
import ca.ulaval.glo4003.cipher.api.response.CipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.DeCipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.KeyResponse;
import ca.ulaval.glo4003.cipher.domain.CipherHelper;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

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

	//TODO clean up dans service
	@GET
	@Path("/help/cipher/AES")
	@Produces(MediaType.APPLICATION_JSON)
	public Response helpCipherValue(CipherRequest cipherRequest)
			throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
		SecretKey secretKey = new SecretKeySpec(cipherRequest.getKey().getBytes(), "AES");
		cipher.init(Cipher.ENCRYPT_MODE, secretKey);
		CipherValueResponse cipherValueResponse = new CipherValueResponse();
		cipherValueResponse.setCipherValue(new CipherHelper().cipherValue(cipher, cipherRequest.getValueToCipher()));
		return Response.ok(cipherValueResponse).build();
	}

	//TODO clean up dans service
	@GET
	@Path("/help/decipher/AES")
	@Produces(MediaType.APPLICATION_JSON)
	public Response helpDeCipherValue(DeCipherRequest deCipherRequest)
			throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
		SecretKey secretKey = new SecretKeySpec(deCipherRequest.getKey().getBytes(), "AES");
		cipher.init(Cipher.DECRYPT_MODE, secretKey);
		DeCipherValueResponse deCipherValueResponse = new DeCipherValueResponse();
		deCipherValueResponse.setDeCipherValue(
				new CipherHelper().deCipherValue(cipher, deCipherRequest.getValueToDeCipher()));
		return Response.ok(deCipherValueResponse).build();
	}

}
