package halima.idouaksim.transferservice.commands.commands;

import halima.idouaksim.transferservice.enums.TransferType;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AddTransferCommand(

        @TargetAggregateIdentifier
        String id,

        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type

) {
}