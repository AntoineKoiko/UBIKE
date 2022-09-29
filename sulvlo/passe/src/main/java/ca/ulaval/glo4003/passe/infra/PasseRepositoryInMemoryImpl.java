package ca.ulaval.glo4003.passe.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.domain.Passe;
import ca.ulaval.glo4003.passe.domain.PasseRepository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component(uniqueName = "passeRepository")
public class PasseRepositoryInMemoryImpl implements PasseRepository {
    private final Map<UUID, Passe> passes;

    public PasseRepositoryInMemoryImpl(@Autowired(uniqueName = "passes") Map<UUID, Passe> passes) {
        this.passes = passes;
    }

    @Override
    public void save(Passe passe) {
        passes.putIfAbsent(passe.id(), passe);
    }

    @Override
    public Passe findById(UUID passeId) {
        return passes.values()
                .stream()
                .filter(passe -> passe.id().equals(passeId))
                .findFirst().orElse(null);
    }

    @Override
    public List<Passe> findUserPasse(String userId) {
        return passes.values()
                .stream()
                .filter(passe -> passe.userId().equals(userId))
                .collect(Collectors.toList());
    }
}
