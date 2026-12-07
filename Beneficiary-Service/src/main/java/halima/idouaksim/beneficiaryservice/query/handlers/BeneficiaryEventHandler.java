package halima.idouaksim.beneficiaryservice.query.handlers;

import halima.idouaksim.beneficiaryservice.events.*;
import halima.idouaksim.beneficiaryservice.query.entities.Beneficiary;
import halima.idouaksim.beneficiaryservice.query.repository.BeneficiaryRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@ProcessingGroup("beneficiary")
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.id())
                .firstName(event.firstName())
                .lastName(event.lastName())
                .rib(event.rib())
                .type(event.type())
                .build();

        beneficiaryRepository.save(beneficiary);
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {

        Beneficiary beneficiary = beneficiaryRepository
                .findById(event.id())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Beneficiary not found"
                        )
                );

        beneficiary.setFirstName(event.firstName());
        beneficiary.setLastName(event.lastName());
        beneficiary.setRib(event.rib());
        beneficiary.setType(event.type());

        beneficiaryRepository.save(beneficiary);
    }

    @EventHandler
    public void on(BeneficiaryDeletedEvent event) {

        beneficiaryRepository.deleteById(event.id());
    }
}