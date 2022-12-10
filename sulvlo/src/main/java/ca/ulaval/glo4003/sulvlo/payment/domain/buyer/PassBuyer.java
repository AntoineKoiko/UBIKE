package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

import java.util.List;
import java.util.stream.Collectors;

public class PassBuyer {
    private final Idul idul;
    private final List<BasicPassDto> basicPassDtos;
    private final List<Term> ownedActiveTerms;
    private final PassFactory passFactory;

    public PassBuyer(Idul idul, List<BasicPassDto> basicPassDtos, List<Term> ownedActiveTerms, PassFactory passFactory) {
        this.idul = idul;
        this.basicPassDtos = basicPassDtos;
        this.ownedActiveTerms = ownedActiveTerms;
        this.passFactory = passFactory;
    }

    public void addPass(BasicPassDto passDto){
        if (basicPassDtos.stream().anyMatch(basicPassDto -> basicPassDto.term().equals(passDto.term()))){
            throw new RuntimeException("Duplicate pass on term");
        }else if (ownedActiveTerms.contains(passDto.term())){
            throw new RuntimeException("Already an active pass for this term");
        }
        basicPassDtos.add(passDto);
    }

    public List<BuyablePass> buyAllPasses(PaymentInfo paymentInfo){
        List<BuyablePass> passes = basicPassDtos.stream()
                .map(basicPassDto -> {
                    BuyablePass pass = passFactory.createBasicPass(basicPassDto, paymentInfo);
                    pass.charge(basicPassDto.passTimeDuration().getPrice());
                    return pass;
                }).collect(Collectors.toList());
        basicPassDtos.clear();
        return passes;
    }

}
