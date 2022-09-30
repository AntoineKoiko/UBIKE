package ca.ulaval.glo4003.passe.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.service.PasseDto;
import ca.ulaval.glo4003.session.domain.Session;
import ca.ulaval.glo4003.session.domain.SessionFactory;

import java.util.UUID;

@Component(uniqueName = "passeFactory")
public class PasseFactory {

	private final SessionFactory sessionFactory;

	public PasseFactory(@Autowired(uniqueName = "sessionFactory") SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	public Passe createPasse(PasseDto passeDto) {
		Session session = sessionFactory.create(passeDto.session());
		return new Passe(UUID.randomUUID(), passeDto.userId(),
				passeDto.instantBilling(), passeDto.type(), session);
	}
}
