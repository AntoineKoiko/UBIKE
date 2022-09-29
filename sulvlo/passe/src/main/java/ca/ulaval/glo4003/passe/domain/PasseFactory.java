package ca.ulaval.glo4003.passe.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.passe.service.PasseDto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component(uniqueName = "passeFactory")
public class PasseFactory {

    private final Map<String, String> validityStartBySession;
    private final Map<String, String> validityEndBySession;
    private final PasseRepository passeRepository;

    public PasseFactory(@Autowired(uniqueName = "passeRepository") PasseRepository passeRepository) {
        //TODO: check utility of repository
        this.passeRepository = passeRepository;
        this.validityStartBySession = new HashMap<>();
        this.validityEndBySession = new HashMap<>();

        //A2022
        this.validityStartBySession.putIfAbsent("A2022", "2022-09-06");
        this.validityEndBySession.putIfAbsent("A2022", "2023-01-09");

        //H2023
        this.validityStartBySession.putIfAbsent("H2023", "2023-01-09");
        this.validityEndBySession.putIfAbsent("H2023", "2023-05-01");

        //E2023
        this.validityStartBySession.putIfAbsent("E2023", "2023-05-01");
        this.validityEndBySession.putIfAbsent("E2023", "2023-08-11");
    }

    public Passe createPasse(PasseDto passeDto) {
        //TODO: verification si session n'existe pas
        String validityStartStr = validityStartBySession.get(passeDto.session());
        String validityEndStr = validityEndBySession.get(passeDto.session());

        LocalDate validityStart = LocalDate.parse(validityStartStr, DateTimeFormatter.ISO_LOCAL_DATE);
        LocalDate validityEnd = LocalDate.parse(validityEndStr, DateTimeFormatter.ISO_LOCAL_DATE);
        return new Passe(UUID.randomUUID(), passeDto.userId(), validityStart,
                validityEnd, passeDto.instantBilling(), passeDto.type());
    }
}
