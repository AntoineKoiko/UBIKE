package ca.ulaval.glo4003.sulvlo.cipher.http;

import ca.ulaval.glo4003.cipher.http.CipherFilter;
import ca.ulaval.glo4003.cipher.http.DeCipherInterceptor;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.CipherService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import com.fasterxml.jackson.databind.ObjectMapper;

@InjectionFactory
public class ProviderInjectionFactory {
	@Component(uniqueName = "deCipherInterceptor")
	@Register
	public DeCipherInterceptor deCipherInterceptor(
			@Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper objectMapper,
			@Autowired(uniqueName = "cipherService") CipherService cipherService,
			@Autowired(uniqueName = "cipherKeyService") CipherKeyService cipherKeyService) {
		return new DeCipherInterceptor(objectMapper, cipherService, cipherKeyService);
	}

	@Component(uniqueName = "cipherFilter")
	@Register
	public CipherFilter createCipherFilter(@Autowired(uniqueName = "cipherService") CipherService cipherService,
	                                       @Autowired(uniqueName = "cipherKeyService") CipherKeyService cipherKeyService) {
		return new CipherFilter(cipherKeyService, cipherService);
	}
}
