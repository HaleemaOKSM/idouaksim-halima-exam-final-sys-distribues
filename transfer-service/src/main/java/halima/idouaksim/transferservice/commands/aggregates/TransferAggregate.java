package halima.idouaksim.transferservice.commands.aggregates;

import halima.idouaksim.transferservice.commands.commands.*;
import halima.idouaksim.transferservice.enums.*;
import halima.idouaksim.transferservice.events.*;

import lombok.NoArgsConstructor;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Aggregate
@NoArgsConstructor
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;

    // ==============================
    // CREATION DU VIREMENT
    // ==============================

    @CommandHandler
    public TransferAggregate(AddTransferCommand command) {

        // Vérification du bénéficiaire

        if (command.beneficiaryId() == null ||
                command.beneficiaryId().isBlank()) {

            throw new IllegalArgumentException(
                    "Beneficiary ID is required"
            );
        }

        // Vérification du montant

        if (command.amount() == null ||
                command.amount().compareTo(
                        new BigDecimal("100")
                ) <= 0) {

            throw new IllegalArgumentException(
                    "Transfer amount must be greater than 100 DH"
            );
        }

        // Vérification du RIB source

        if (!validateRib(command.sourceRib())) {

            throw new IllegalArgumentException(
                    "Invalid source RIB"
            );
        }

        // Vérification du solde

        if (!checkBalance(
                command.sourceRib(),
                command.amount()
        )) {

            throw new IllegalArgumentException(
                    "Insufficient balance"
            );
        }

        // Vérification du type

        if (command.type() == null) {

            throw new IllegalArgumentException(
                    "Transfer type is required"
            );
        }

        // Génération de l'événement

        AggregateLifecycle.apply(
                new TransferCreatedEvent(
                        command.id(),
                        command.beneficiaryId(),
                        command.sourceRib(),
                        command.amount(),
                        command.description(),
                        command.date(),
                        command.type(),
                        TransferStatus.PENDING
                )
        );
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {

        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.sourceRib = event.sourceRib();
        this.amount = event.amount();
        this.description = event.description();
        this.date = event.date();
        this.type = event.type();
        this.status = event.status();
    }

    // ==============================
    // MODIFICATION DE L'ETAT
    // ==============================

    @CommandHandler
    public void handle(
            UpdateTransferStatusCommand command
    ) {

        if (!isValidTransition(
                this.status,
                command.status()
        )) {

            throw new IllegalStateException(
                    "Invalid status transition from "
                            + this.status
                            + " to "
                            + command.status()
            );
        }

        AggregateLifecycle.apply(
                new TransferStatusUpdatedEvent(
                        command.id(),
                        this.status,
                        command.status()
                )
        );
    }

    @EventSourcingHandler
    public void on(
            TransferStatusUpdatedEvent event
    ) {

        this.status = event.newStatus();
    }

    // ==============================
    // REGLES METIER
    // ==============================

    private boolean validateRib(String rib) {

        return rib != null &&
                rib.matches("\\d{24}");
    }

    // Simulation du service bancaire

    private boolean checkBalance(
            String sourceRib,
            BigDecimal amount
    ) {

        BigDecimal availableBalance =
                new BigDecimal("10000");

        return availableBalance.compareTo(amount) >= 0;
    }

    // Vérification des transitions

    private boolean isValidTransition(
            TransferStatus currentStatus,
            TransferStatus newStatus
    ) {

        if (newStatus == null) {
            return false;
        }

        if (currentStatus != TransferStatus.PENDING) {
            return false;
        }

        return newStatus == TransferStatus.EXECUTED
                || newStatus == TransferStatus.REJECTED
                || newStatus == TransferStatus.CANCELED;
    }
}