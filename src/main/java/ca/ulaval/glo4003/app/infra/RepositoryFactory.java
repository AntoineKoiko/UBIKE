package ca.ulaval.glo4003.app.infra;

import ca.ulaval.glo4003.user.infra.UserRepositoryInMemoryImpl;
import com.google.common.collect.Lists;

import java.util.HashMap;
import java.util.List;

public class RepositoryFactory {

	public List<Object> createRepository() {
		return Lists.newArrayList(new UserRepositoryInMemoryImpl(new HashMap<>()));
	}
}
