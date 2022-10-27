package ca.ulaval.glo4003.cipher.http;


import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.core.domain.CipherEntity;
import ca.ulaval.glo4003.core.domain.CipherMapper;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class CipherFilter implements ContainerResponseFilter {
	private static final Logger LOGGER = LoggerFactory.getLogger(CipherFilter.class);

	private final CipherKeyService cipherKeyService;
	private final CipherMapper cipherMapper;

	public CipherFilter(CipherKeyService cipherKeyService, CipherMapper cipherMapper) {
		this.cipherKeyService = cipherKeyService;
		this.cipherMapper = cipherMapper;
	}

	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
		CipherEntity cipherEntity = cipherKeyService.findCipherEntityKeyById(requestContext.getHeaders());
		Optional.ofNullable(cipherEntity).ifPresentOrElse(entity -> cipherMapper.cipher(responseContext.getEntity(),
				entity), () -> LOGGER.info("Cannot cipher for user be sure to have a generated key"));
	}
}
