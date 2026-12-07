package halima.idouaksim.transferservice.commands.dto;

import halima.idouaksim.transferservice.enums.TransferStatus;

public record UpdateTransferStatusRequestDTO(

        TransferStatus status

) {
}