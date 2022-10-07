package ca.ulaval.glo4003.cipher.http;

import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.CipherService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Optional;


public class DeCipherInterceptor implements ReaderInterceptor {
	private static final Logger LOGGER = LoggerFactory.getLogger(DeCipherInterceptor.class);
	private final ObjectMapper mapper;
	private final CipherService cipherService;
	private final CipherKeyService cipherKeyService;

	public DeCipherInterceptor(ObjectMapper mapper, CipherService cipherService,
	                           CipherKeyService cipherKeyService) {
		this.mapper = mapper;
		this.cipherService = cipherService;
		this.cipherKeyService = cipherKeyService;
	}

	@Override
	public Object aroundReadFrom(ReaderInterceptorContext context)
			throws IOException, WebApplicationException {
		Object objectToCipher = mapper.readValue(context.getInputStream(), context.getType());
		Optional.ofNullable(cipherKeyService.findCipherEntityKeyById(context.getHeaders()))
				.ifPresentOrElse(cipherEntity -> cipherService.deCipher(objectToCipher, cipherEntity),
						() -> LOGGER.info("Cannot deCipher for user be sure to have a generated key"));
		context.setInputStream(new ByteArrayInputStream(mapper.writeValueAsString(objectToCipher).getBytes()));
		return context.proceed();
	}
}