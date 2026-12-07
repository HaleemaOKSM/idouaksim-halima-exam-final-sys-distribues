package halima.idouaksim.transferservice.mcp;

import halima.idouaksim.transferservice.enums.TransferStatus;
import halima.idouaksim.transferservice.query.entities.Transfer;
import halima.idouaksim.transferservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferTools {

    private final QueryGateway queryGateway;

    @Tool(
            name = "getAllTransfers",
            description = "Retourner la liste de tous les virements"
    )
    public List<Transfer> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(
                        Transfer.class
                )
        ).join();
    }

    @Tool(
            name = "getTransferById",
            description = "Rechercher un virement par son identifiant"
    )
    public Transfer getTransferById(
            @ToolParam(description = "Identifiant du virement")
            String id
    ) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(
                        Transfer.class
                )
        ).join();
    }

    @Tool(
            name = "getTransfersByBeneficiary",
            description = "Consulter les virements associés à un bénéficiaire"
    )
    public List<Transfer> getTransfersByBeneficiary(
            @ToolParam(description = "Identifiant du bénéficiaire")
            String beneficiaryId
    ) {

        return queryGateway.query(
                new GetTransfersByBeneficiaryQuery(
                        beneficiaryId
                ),
                ResponseTypes.multipleInstancesOf(
                        Transfer.class
                )
        ).join();
    }

    @Tool(
            name = "getTransfersByStatus",
            description = """
                Retourner les virements selon leur état :
                PENDING, EXECUTED, REJECTED ou CANCELED
                """
    )
    public List<Transfer> getTransfersByStatus(
            @ToolParam(description = "Etat du virement")
            TransferStatus status
    ) {

        return getAllTransfers()
                .stream()
                .filter(t -> t.getStatus() == status)
                .toList();
    }

    @Tool(
            name = "countTransfers",
            description = "Retourner le nombre total de virements"
    )
    public long countTransfers() {

        return getAllTransfers().size();
    }

    @Tool(
            name = "getTotalExecutedAmount",
            description = "Calculer le montant total des virements exécutés en DH"
    )
    public BigDecimal getTotalExecutedAmount() {

        return getAllTransfers()
                .stream()
                .filter(t ->
                        t.getStatus() == TransferStatus.EXECUTED
                )
                .map(Transfer::getAmount)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );
    }
}