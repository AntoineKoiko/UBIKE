package ca.ulaval.glo4003.cipher.http;


import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.CipherService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;

public class CipherFilter implements ContainerResponseFilter {
	private final CipherKeyService cipherKeyService;
	private final CipherService cipherService;

	public CipherFilter(CipherKeyService cipherKeyService, CipherService cipherService) {
		this.cipherKeyService = cipherKeyService;
		this.cipherService = cipherService;
	}

	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
		String cipherServerKey = cipherKeyService.findServerKeyById(requestContext.getHeaders());
		cipherService.cipher(responseContext.getEntity(), cipherServerKey);

	}
}
