package halima.idouaksim.beneficiaryservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteBeneficiaryCommand(

        @TargetAggregateIdentifier
        String id

) {
}