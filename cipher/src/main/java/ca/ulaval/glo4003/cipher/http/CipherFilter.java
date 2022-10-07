package ca.ulaval.glo4003.cipher.http;


import ca.ulaval.glo4003.cipher.domain.CipherEntity;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.CipherService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class CipherFilter implements ContainerResponseFilter {
	private static final Logger LOGGER = LoggerFactory.getLogger(CipherFilter.class);

	private final CipherKeyService cipherKeyService;
	private final CipherService cipherService;

	public CipherFilter(CipherKeyService cipherKeyService, CipherService cipherService) {
		this.cipherKeyService = cipherKeyService;
		this.cipherService = cipherService;
	}

	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
		CipherEntity cipherEntity = cipherKeyService.findCipherEntityKeyById(requestContext.getHeaders());
		Optional.ofNullable(cipherEntity).ifPresentOrElse(entity -> cipherService.cipher(responseContext.getEntity(),
				entity), () -> LOGGER.warn("Cannot cipher for user be sure to have a generated key"));
	}
}
