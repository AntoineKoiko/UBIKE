package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.common.domain.exception.InvalidParameterErrorException;
import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
	@Mock
	private UserFactory userFactory;
	@Mock
	private UserRepository userRepository;
	@InjectMocks
	private UserService userService;

	@Test
	void givenRequest_whenCreateUser_thenCreateUser() throws InvalidParameterErrorException {
		//given
		UserCreationDto request = getAnyRequest();
		//when
		userService.createUser(request);
		//then
		Mockito.verify(userFactory, Mockito.times(1)).createUser(request);
	}

	@Test
	void givenRequest_whenCreateUser_thenSaveUser() throws InvalidParameterErrorException {
		//given
		UserCreationDto request = getAnyRequest();
		User anyUser = getAnyUser();
		Mockito.when(userFactory.createUser(request)).thenReturn(anyUser);
		//when
		userService.createUser(request);
		//then
		Mockito.verify(userRepository, Mockito.times(1)).save(anyUser);
	}

	private User getAnyUser() throws InvalidParameterErrorException {
		return new User(new LoginInfo(new Email("dasd@qq.co"), "pwd"),
				new Identification("anyFistName",
						"anyLastName", LocalDate.now(), Gender.MALE, "SEBEV123"));
	}

	private UserCreationDto getAnyRequest() throws InvalidParameterErrorException {
		return new UserCreationDto("anyFistName", "anyLastName", LocalDate.now(),
				Gender.MALE, "SEBEV123", new Email("dasd@qq.co"), "pwd");
	}
}