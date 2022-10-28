package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class UserFactoryTest {
	private final String anyFirstName = "name";
	private final String anyLastName = "lastName";
	private final Gender anyGender = Gender.FEMALE;
	private final String anyPwd = "pwd";
	@Mock
	private UserRepository userRepository;
	@InjectMocks
	private UserFactory userFactory;

	@Test
	void givenUserCreationDto_whenCreateUser_thenUserIsCreatedWithSameName() {
		//Given
		UserCreationDto validCreationDto =
				new UserCreationDto(anyFirstName, anyLastName, LocalDate.of(1997, 06, 06), anyGender, new Idul("SEBEV"),
						new Email("sebbvc@gmail.com"), anyPwd);
		//When
		User user = userFactory.createUser(validCreationDto);
		//Then
		Assertions.assertEquals(anyFirstName, user.identification().getFirstName());
	}

	@Test
	void givenAlreadyPresentEmail_whenCreateUser_thenRuntimeException() {
		//Given
		Email email = new Email("sebbvc@gmail.com");
		Mockito.when(userRepository.findByEmail(email)).thenReturn(mockAnyUser());
		UserCreationDto validCreationDto =
				new UserCreationDto(anyFirstName, anyLastName, LocalDate.of(1997, 06, 06), anyGender, new Idul("SEBEV"),
						email, anyPwd);
		//When
		Executable userCreationExc = () -> userFactory.createUser(validCreationDto);
		//Then
		Assertions.assertThrows(RuntimeException.class, userCreationExc);
	}

	private static User mockAnyUser() {
		return new User(Mockito.mock(LoginInfo.class), Mockito.mock(
				Identification.class));
	}

	@Test
	void givenAlreadyPresentIdul_whenCreateUser_thenRuntimeException() {
		//Given
		Idul idul = new Idul("SEBEV");
		Mockito.when(userRepository.findByIdul(idul)).thenReturn(mockAnyUser());
		UserCreationDto validCreationDto =
				new UserCreationDto(anyFirstName, anyLastName, LocalDate.of(1997, 06, 06), anyGender, idul,
						new Email("sebbvc@gmail.com"), anyPwd);
		//When
		Executable userCreationExc = () -> userFactory.createUser(validCreationDto);
		//Then
		Assertions.assertThrows(RuntimeException.class, userCreationExc);
	}
}