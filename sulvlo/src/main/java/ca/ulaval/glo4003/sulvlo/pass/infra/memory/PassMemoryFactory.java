package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPass;
import ca.ulaval.glo4003.sulvlo.pass.domain.WhitePass;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "passMemoryFactory")
public class PassMemoryFactory {


    public BasicPass createBasicPass(BasicPassInfraDto dto, BillingAccount billingAccount) {
        return new BasicPass(dto.term(), dto.freeTimeDurationMinutes(), dto.frequency(), dto.billingType(),
                billingAccount, dto.passNumber());
    }


    public List<WhitePass> createWhitePass(List<WhitePassInfraDto> whitePassInfraDtos) {
        return whitePassInfraDtos.stream().map(whitePassInfraDto -> new WhitePass(whitePassInfraDto.passNumber()))
                .collect(Collectors.toList());
    }
}
