package halima.idouaksim.transferservice.commands.dto;

import halima.idouaksim.transferservice.enums.TransferType;

import java.math.BigDecimal;

public record AddTransferRequestDTO(

        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        TransferType type

) {
}