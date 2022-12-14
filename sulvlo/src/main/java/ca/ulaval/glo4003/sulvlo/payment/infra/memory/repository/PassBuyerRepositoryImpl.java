package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PassBuyerMemoryFactory;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "passBuyerRepository")
public class PassBuyerRepositoryImpl implements PassBuyerRepository {
    private final PassBuyerMemoryFactory passBuyerMemoryFactory;
    private final PassWalletRepository passWalletRepository;
    private final BasicPassOrderDtoDao basicPassOrderDtoDao;

    private final BillingAccountRepository billingAccountRepository;

    public PassBuyerRepositoryImpl(@Autowired(uniqueName = "passBuyerMemoryFactory") PassBuyerMemoryFactory passBuyerMemoryFactory,
                                   @Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository,
                                   @Autowired(uniqueName = "basicPassOrderDtoDao") BasicPassOrderDtoDao basicPassOrderDtoDao,
                                   @Autowired(uniqueName = "billingAccountRepository") BillingAccountRepository billingAccountRepository) {
        this.passBuyerMemoryFactory = passBuyerMemoryFactory;
        this.passWalletRepository = passWalletRepository;
        this.basicPassOrderDtoDao = basicPassOrderDtoDao;
        this.billingAccountRepository = billingAccountRepository;
    }

    @Override
    public PassBuyer findByIdul(Idul idul) {
        List<BasicPassOrderInfraDto> basicPassOrderInfraDtos = basicPassOrderDtoDao.findByIdul(idul);
        BillingAccount billingAccount = billingAccountRepository.findAnyByIdul(idul);

        return passBuyerMemoryFactory.createPassBuyer(idul, basicPassOrderInfraDtos, passWalletRepository.findByIdul(idul), billingAccount);
    }

    @Override
    public PassBuyer findByIdulAndPaymentInfoNumber(Idul idul, String paymentInfoNumber) {
        List<BasicPassOrderInfraDto> basicPassOrderInfraDtos = basicPassOrderDtoDao.findByIdul(idul);
        BillingAccount billingAccount = billingAccountRepository.findByIdulWithPaymentInfoNumber(idul, paymentInfoNumber);

        return passBuyerMemoryFactory.createPassBuyer(idul, basicPassOrderInfraDtos, passWalletRepository.findByIdul(idul), billingAccount);
    }

    @Override
    public void save(PassBuyer passBuyer) {
        basicPassOrderDtoDao.save(passBuyer.getBasicPassOrderDtos().stream()
                .map(dto -> new BasicPassOrderInfraDto(passBuyer.getIdul(), dto.term(), dto.passTimeDuration(),
                        dto.frequency(), dto.billingType())).collect(Collectors.toList()));

        passWalletRepository.update(passBuyer.getPassWallet());

        billingAccountRepository.update(passBuyer.getBillingAccount());
    }

    @Override
    public void update(PassBuyer passBuyer) {
        basicPassOrderDtoDao.update(passBuyer.getBasicPassOrderDtos().stream()
                .map(dto -> new BasicPassOrderInfraDto(passBuyer.getIdul(), dto.term(), dto.passTimeDuration(),
                        dto.frequency(), dto.billingType())).collect(Collectors.toList()));

        passWalletRepository.update(passBuyer.getPassWallet());

        billingAccountRepository.update(passBuyer.getBillingAccount());
    }
}
