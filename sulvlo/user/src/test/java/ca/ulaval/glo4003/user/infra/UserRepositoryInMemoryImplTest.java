package ca.ulaval.glo4003.user.infra;

import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class UserRepositoryInMemoryImplTest {

	private UserRepositoryInMemoryImpl userRepositoryInMemory;
	private Email email;

	private Idul idul;

	@Mock
	private LoginInfo loginInfo;

	@Mock
	private Identification identification;

	@InjectMocks
	private User user;

	@BeforeEach
	void createUserInRepository() {
		this.user = new User(loginInfo, identification);
		this.email = new Email("mail@contact.com");
		this.idul = new Idul("JELES1");
		lenient().when(loginInfo.getEmail()).thenReturn(email);
		lenient().when(identification.getIDUL()).thenReturn(idul);

		Map<Idul, User> userMap = new HashMap<>();
		userMap.put(idul, user);
		this.userRepositoryInMemory = new UserRepositoryInMemoryImpl(userMap);
	}

	@Test
	void givenUser_whenSaveInRepostiroy_thenUserIsSaved() {
		//Given
		Email anyEmail = new Email("non@gmail.com");
		LoginInfo loginInfo = new LoginInfo(anyEmail, "124");
		Idul idul = new Idul("AUJON1");
		ContactInfo contactInfo = new ContactInfo(anyEmail, Language.FR);
		Identification identification = new Identification("jean", "lessage", LocalDate.now(),
				Gender.MALE, idul, contactInfo, Role.CLIENT);
		User user = new User(loginInfo, identification);
		//When
		userRepositoryInMemory.save(user);
		//Then
		User userRetrieve = userRepositoryInMemory.findByIdul(idul);
		Assertions.assertNotNull(userRetrieve);
	}

	@Test
	void givenEmail_whenFindByEmail_thenUserIsReturn() {
		//when
		User user = userRepositoryInMemory.findByEmail(email);
		//then
		Assertions.assertNotNull(user);
		Assertions.assertEquals(user.identification().getIDUL().getValue(), idul.getValue());
	}

	@Test
	void givenIdul_whenFindByIdul_thenUserIsReturn() {
		//when
		User user = userRepositoryInMemory.findByIdul(idul);
		//then
		Assertions.assertNotNull(user);
		Assertions.assertEquals(user.loginInfo().getEmail().toString(), email.toString());
	}

	@Test
	void givenIdul_whenUserNotPresent_thenNullIsReturn() {
		//Given
		Idul idulNotPresent = new Idul("JELES2");
		//when
		User user = userRepositoryInMemory.findByIdul(idulNotPresent);
		//then
		Assertions.assertNull(user);
	}

	@Test
	void givenEmail_whenUserNotPresent_thenNullIsReturn() {
		//Given
		Email emailNotPresent = new Email("mail@contact.fr");
		//When
		User user = userRepositoryInMemory.findByEmail(emailNotPresent);
		//Then
		Assertions.assertNull(user);
	}
}