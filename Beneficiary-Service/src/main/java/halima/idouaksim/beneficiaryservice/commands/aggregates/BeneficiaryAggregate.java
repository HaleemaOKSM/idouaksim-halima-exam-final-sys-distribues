package halima.idouaksim.beneficiaryservice.commands.aggregates;

import halima.idouaksim.beneficiaryservice.commands.commands.*;
import halima.idouaksim.beneficiaryservice.enums.PersonType;
import halima.idouaksim.beneficiaryservice.events.*;

import lombok.NoArgsConstructor;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType type;


    @CommandHandler
    public BeneficiaryAggregate(
            AddBeneficiaryCommand command
    ) {

        validateBeneficiary(
                command.firstName(),
                command.lastName(),
                command.rib(),
                command.type()
        );

        AggregateLifecycle.apply(
                new BeneficiaryCreatedEvent(
                        command.id(),
                        command.firstName(),
                        command.lastName(),
                        command.rib(),
                        command.type()
                )
        );
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.id();
        this.firstName = event.firstName();
        this.lastName = event.lastName();
        this.rib = event.rib();
        this.type = event.type();
    }


    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {

        validateBeneficiary(
                command.firstName(),
                command.lastName(),
                command.rib(),
                command.type()
        );

        AggregateLifecycle.apply(
                new BeneficiaryUpdatedEvent(
                        command.id(),
                        command.firstName(),
                        command.lastName(),
                        command.rib(),
                        command.type()
                )
        );
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {

        this.firstName = event.firstName();
        this.lastName = event.lastName();
        this.rib = event.rib();
        this.type = event.type();
    }


    @CommandHandler
    public void handle(DeleteBeneficiaryCommand command) {

        AggregateLifecycle.apply(
                new BeneficiaryDeletedEvent(command.id())
        );
    }

    @EventSourcingHandler
    public void on(BeneficiaryDeletedEvent event) {

        AggregateLifecycle.markDeleted();
    }


    private void validateBeneficiary(
            String firstName,
            String lastName,
            String rib,
            PersonType type
    ) {

        if (lastName == null || lastName.isBlank()) {

            throw new IllegalArgumentException(
                    "Last name is required"
            );
        }

        if (type == null) {

            throw new IllegalArgumentException(
                    "Person type is required"
            );
        }

        if (type == PersonType.PHYSIQUE &&
                (firstName == null || firstName.isBlank())) {

            throw new IllegalArgumentException(
                    "First name is required"
            );
        }

        if (!validateRib(rib)) {

            throw new IllegalArgumentException(
                    "Invalid RIB: RIB must contain 24 digits"
            );
        }
    }


    private boolean validateRib(String rib) {

        return rib != null &&
                rib.matches("\\d{24}");
    }
}