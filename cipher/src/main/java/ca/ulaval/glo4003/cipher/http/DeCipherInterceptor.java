package ca.ulaval.glo4003.cipher.http;

import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.DeCipherService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;


public class DeCipherInterceptor implements ReaderInterceptor {
	private final ObjectMapper mapper;
	private final DeCipherService deCipherService;
	private final CipherKeyService cipherKeyService;

	public DeCipherInterceptor(ObjectMapper mapper, DeCipherService deCipherService,
	                           CipherKeyService cipherKeyService) {
		this.mapper = mapper;
		this.deCipherService = deCipherService;
		this.cipherKeyService = cipherKeyService;
	}

	@Override
	public Object aroundReadFrom(ReaderInterceptorContext context)
			throws IOException, WebApplicationException {
		Object cipherObject = mapper.readValue(context.getInputStream(), context.getType());
		deCipherService.deCipher(cipherObject, cipherKeyService.findServerKeyById(context.getHeaders()));
		context.setInputStream(new ByteArrayInputStream(mapper.writeValueAsString(cipherObject).getBytes()));
		return context.proceed();
	}
}