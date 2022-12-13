package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.PassDao;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "passDao")
public class PassDaoImpl implements PassDao {
    private final List<BasicPassInfraDto> basicPassInfraDtos;
    private final List<WhitePassInfraDto> whitePassInfraDtos;

    public PassDaoImpl(@Autowired(uniqueName = "basicPassInfraDtos") List<BasicPassInfraDto> basicPassInfraDtos,
                       @Autowired(uniqueName = "whitePassInfraDtos") List<WhitePassInfraDto> whitePassInfraDtos) {
        this.basicPassInfraDtos = basicPassInfraDtos;
        this.whitePassInfraDtos = whitePassInfraDtos;
    }

    @Override
    public List<BasicPassInfraDto> findBasicPassByIdul(Idul idul) {
        return basicPassInfraDtos.stream().filter(dto -> dto.idul().equals(idul)).collect(Collectors.toList());
    }

    @Override
    public List<WhitePassInfraDto> findWhitePassByIdul(Idul idul) {
        return whitePassInfraDtos.stream().filter(dto -> dto.idul().equals(idul)).collect(Collectors.toList());
    }

    @Override
    public void update(BasicPassInfraDto basicPassInfraDto) {
        Optional<BasicPassInfraDto> dtoToUpdate = basicPassInfraDtos.stream()
                .filter(dto -> dto.idul().equals(basicPassInfraDto.idul()))
                .filter(dto -> dto.term().termCode().equals(basicPassInfraDto.term().termCode())).findFirst();

        dtoToUpdate.ifPresent(basicPassInfraDtos::remove);

        basicPassInfraDtos.add(basicPassInfraDto);
    }

    @Override
    public void update(WhitePassInfraDto whitePassInfraDto) {
        Optional<WhitePassInfraDto> dtoToUpdate = whitePassInfraDtos.stream()
                .filter(dto -> dto.idul().equals(whitePassInfraDto.idul()))
                .findFirst();

        dtoToUpdate.ifPresent(whitePassInfraDtos::remove);
        whitePassInfraDtos.add(whitePassInfraDto);
    }
}
