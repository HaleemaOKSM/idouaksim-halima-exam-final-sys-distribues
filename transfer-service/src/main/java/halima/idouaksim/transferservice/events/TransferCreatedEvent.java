package halima.idouaksim.transferservice.events;

import halima.idouaksim.transferservice.enums.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferCreatedEvent(

        String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type,
        TransferStatus status

) {
}