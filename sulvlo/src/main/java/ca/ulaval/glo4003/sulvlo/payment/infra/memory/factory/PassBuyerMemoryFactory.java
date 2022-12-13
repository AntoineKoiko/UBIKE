package ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.AccActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderInfraDto;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "passBuyerMemoryFactory")
public class PassBuyerMemoryFactory {
    public final PassFactory passFactory;
    private final AccActivationGenerator accActivationGenerator;

    public PassBuyerMemoryFactory(@Autowired(uniqueName = "accActivationGenerator") AccActivationGenerator accActivationGenerator,
                                  @Autowired(uniqueName = "passFactory") PassFactory passFactory) {
        this.accActivationGenerator = accActivationGenerator;
        this.passFactory = passFactory;
    }

    public PassBuyer createPassBuyer(Idul idul, List<BasicPassOrderInfraDto> basicPassOrderDtos,
                                     PassWallet passWallet, BillingAccount billingAccount) {
        return new PassBuyer(idul, fromInfra(basicPassOrderDtos), passWallet,
                passFactory, accActivationGenerator, billingAccount);
    }

    private List<BasicPassOrderDto> fromInfra(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos) {
        return basicPassOrderInfraDtos.stream()
                .map(dto -> new BasicPassOrderDto(dto.term(), dto.passTimeDuration(), dto.frequency(),
                        dto.billingType())).collect(Collectors.toList());
    }
}
