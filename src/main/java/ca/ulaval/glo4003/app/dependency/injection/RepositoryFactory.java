package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.auth.infra.AuthRepositoryImplInMemory;
import ca.ulaval.glo4003.user.infra.UserRepositoryInMemoryImpl;
import com.google.common.collect.Lists;

import java.util.HashMap;
import java.util.List;

public class RepositoryFactory {

	public List<Object> createRepositories() {
		return Lists.newArrayList(new UserRepositoryInMemoryImpl(new HashMap<>()),
				new AuthRepositoryImplInMemory(new HashMap<>()));
	}
}
