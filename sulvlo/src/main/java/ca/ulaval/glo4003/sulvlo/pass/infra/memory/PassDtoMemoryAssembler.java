package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPass;
import ca.ulaval.glo4003.sulvlo.pass.domain.WhitePass;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;

@Component(uniqueName = "passDtoMemoryAssembler")
public class PassDtoMemoryAssembler {

    public WhitePassInfraDto toDto(WhitePass whitePass, Idul idul) {
        return new WhitePassInfraDto(idul, whitePass.passNumber());
    }

    public BasicPassInfraDto toDto(BasicPass basicPass, Idul idul) {
        return new BasicPassInfraDto(basicPass.term(), basicPass.freeTimeDurationMinutes(), basicPass.frequency(),
                basicPass.billingType(), idul, basicPass.passNumber());
    }
}
