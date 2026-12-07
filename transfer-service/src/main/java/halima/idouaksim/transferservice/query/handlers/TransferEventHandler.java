package halima.idouaksim.transferservice.query.handlers;

import halima.idouaksim.transferservice.events.*;
import halima.idouaksim.transferservice.query.entities.Transfer;
import halima.idouaksim.transferservice.query.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@ProcessingGroup("transfer")
public class TransferEventHandler {

    private final TransferRepository transferRepository;

    @EventHandler
    public void on(TransferCreatedEvent event) {

        Transfer transfer = Transfer.builder()
                .id(event.id())
                .beneficiaryId(event.beneficiaryId())
                .sourceRib(event.sourceRib())
                .amount(event.amount())
                .description(event.description())
                .date(event.date())
                .type(event.type())
                .status(event.status())
                .build();

        transferRepository.save(transfer);
    }

    @EventHandler
    public void on(
            TransferStatusUpdatedEvent event
    ) {

        Transfer transfer = transferRepository
                .findById(event.id())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Transfer not found"
                        )
                );

        transfer.setStatus(event.newStatus());

        transferRepository.save(transfer);
    }
}