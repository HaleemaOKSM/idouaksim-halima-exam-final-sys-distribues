package halima.idouaksim.transferservice.events;

import halima.idouaksim.transferservice.enums.TransferStatus;

public record TransferStatusUpdatedEvent(

        String id,
        TransferStatus oldStatus,
        TransferStatus newStatus

) {
}