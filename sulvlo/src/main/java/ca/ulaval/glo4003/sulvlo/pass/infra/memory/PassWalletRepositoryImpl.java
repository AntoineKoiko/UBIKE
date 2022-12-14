package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.*;
import ca.ulaval.glo4003.sulvlo.pass.infra.PassDao;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;

import java.util.ArrayList;
import java.util.List;

@Component(uniqueName = "passWalletRepository")
public class PassWalletRepositoryImpl implements PassWalletRepository {
    private final PassDao passDao;
    private final PassDtoMemoryAssembler passDtoMemoryAssembler;
    private final PassMemoryFactory passMemoryFactory;
    private final BillingAccountRepository billingAccountRepository;

    public PassWalletRepositoryImpl(@Autowired(uniqueName = "passDao") PassDao passDao,
                                    @Autowired(uniqueName = "passDtoMemoryAssembler") PassDtoMemoryAssembler passDtoMemoryAssembler,
                                    @Autowired(uniqueName = "passMemoryFactory") PassMemoryFactory passMemoryFactory,
                                    @Autowired(uniqueName = "billingAccountRepository") BillingAccountRepository billingAccountRepository) {
        this.passDao = passDao;
        this.passDtoMemoryAssembler = passDtoMemoryAssembler;
        this.passMemoryFactory = passMemoryFactory;
        this.billingAccountRepository = billingAccountRepository;
    }

    @Override
    public PassWallet findByIdul(Idul idul) {
        BillingAccount billingAccount = billingAccountRepository.findAnyByIdul(idul);

        List<BasicPass> basicPasses = passDao.findBasicPassByIdul(idul).stream()
                .map(dto -> passMemoryFactory.createBasicPass(dto, billingAccount)).toList();
        List<WhitePass> whitePasses = passMemoryFactory.createWhitePass(passDao.findWhitePassByIdul(idul));

        ArrayList<Pass> passes = new ArrayList<>();

        passes.addAll(basicPasses);
        passes.addAll(whitePasses);

        return new PassWallet(passes, idul);
    }

    @Override
    public void update(PassWallet passWallet) {
        passWallet.getPasses().stream()
                .filter(WhitePass.class::isInstance)
                .map(WhitePass.class::cast)
                .forEach(whitePass -> passDao.update(passDtoMemoryAssembler.toDto(whitePass, passWallet.getIdul())));

        passWallet.getPasses().stream()
                .filter(BasicPass.class::isInstance)
                .map(BasicPass.class::cast)
                .forEach(basicPass -> passDao.update(passDtoMemoryAssembler.toDto(basicPass, passWallet.getIdul())));
    }
}
