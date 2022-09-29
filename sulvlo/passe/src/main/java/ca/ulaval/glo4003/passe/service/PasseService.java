package ca.ulaval.glo4003.passe.service;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.domain.Passe;
import ca.ulaval.glo4003.passe.domain.PasseFactory;
import ca.ulaval.glo4003.passe.domain.PasseRepository;
import ca.ulaval.glo4003.passe.domain.PasseType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component(uniqueName = "passeService")
public class PasseService {
    private final PasseFactory passeFactory;

    private final PasseRepository passeRepository;

    private final Map<PasseType, Float> priceByType;

    public PasseService(@Autowired(uniqueName = "passeFactory") PasseFactory passeFactory,
                        @Autowired(uniqueName = "passeRepository") PasseRepository passeRepository) {
        this.passeFactory = passeFactory;
        this.passeRepository = passeRepository;
        this.priceByType = new HashMap<>();

        this.priceByType.putIfAbsent(PasseType.ILLIMITED_10, 30.0f);
        this.priceByType.putIfAbsent(PasseType.ILLIMITED_30, 50.0f);
    }

    public UUID createPasse(PasseDto passeDto) {
        Passe passe = passeFactory.createPasse(passeDto);
        passeRepository.save(passe);
        return passe.id();
    }

    public Passe findPasse(String id) {
        Passe passe = passeRepository.findById(UUID.fromString(id));
        return passe;
    }

    public List<Passe> findUserPasse(String userId) {
        return passeRepository.findUserPasse(userId);
    }

    public Float getPassePrice(PasseType type) {
        if (!priceByType.containsKey(type)) {
            throw new RuntimeException("The price of this passe is not registered: " + type.toString());
        }
        return priceByType.get(type);
    }
}
