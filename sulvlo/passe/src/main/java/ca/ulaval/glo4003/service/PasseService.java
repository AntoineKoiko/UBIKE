package ca.ulaval.glo4003.service;

import ca.ulaval.glo4003.domain.Passe;
import ca.ulaval.glo4003.domain.PasseFactory;
import ca.ulaval.glo4003.domain.PasseRepository;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;

import java.util.UUID;

@Component(uniqueName = "passeService")
public class PasseService {
    private final PasseFactory passeFactory;

    private final PasseRepository passeRepository;

    public PasseService(@Autowired(uniqueName = "passeFactory") PasseFactory passeFactory,
                        @Autowired(uniqueName = "passeRepository") PasseRepository passeRepository) {
        this.passeFactory = passeFactory;
        this.passeRepository = passeRepository;
    }

    public void createPasse(PasseDto passeDto) {
        Passe passe = passeFactory.createPasse(passeDto);
        passeRepository.save(passe);
    }

    public Passe findPasse(String id) {
        Passe passe = passeRepository.findById(UUID.fromString(id));
        return passe;
    }
}
