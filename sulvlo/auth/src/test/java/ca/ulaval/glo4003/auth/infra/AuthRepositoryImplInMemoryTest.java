package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class AuthRepositoryImplInMemoryTest {
	private AuthRepositoryImplInMemory authRepository;
	private Map<String, Auth> auths;

	@BeforeEach
	void givenAuthRepository() {
		auths = new HashMap<>();
		authRepository = new AuthRepositoryImplInMemory(auths);
	}

	@Test
	void givenAnyAuth_whenSave_thenAuthIsAdded() {
		//given
		Auth auth = Mockito.mock(Auth.class);
		Mockito.when(auth.tokenNumber()).thenReturn(UUID.randomUUID().toString());
		//when
		authRepository.save(auth);
		//then
		Assertions.assertTrue(auths.containsValue(auth));
	}

	@Test
	void givenAuthWithTokenNumberAndHolderNumber_whenFindByTokenNumberWithHolderNumber_thenAuthIsFound() {
		//given
		Auth auth = Mockito.mock(Auth.class);
		String tokenHolder = "SEBEV";
		Mockito.when(auth.tokenNumber()).thenReturn(UUID.randomUUID().toString());
		User user = mockUser(tokenHolder);
		Mockito.when(auth.getUser()).thenReturn(user);
		auths.put(auth.tokenNumber(), auth);
		//when
		Auth foundAuth =
				authRepository.findByTokenNumberWithHolderNumber(auth.tokenNumber(), tokenHolder);
		//then
		Assertions.assertEquals(auth, foundAuth);
	}

	private User mockUser(String tokenHolder) {
		Identification identification = Mockito.mock(Identification.class);
		Mockito.when(identification.getIDUL()).thenReturn(new Idul(tokenHolder));
		return new User(Mockito.mock(LoginInfo.class), identification);
	}
}