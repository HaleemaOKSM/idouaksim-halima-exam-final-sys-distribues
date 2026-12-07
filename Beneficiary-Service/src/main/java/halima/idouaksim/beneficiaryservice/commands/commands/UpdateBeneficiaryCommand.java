package halima.idouaksim.beneficiaryservice.commands.commands;

import halima.idouaksim.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateBeneficiaryCommand(

        @TargetAggregateIdentifier
        String id,

        String firstName,
        String lastName,
        String rib,
        PersonType type

) {
}