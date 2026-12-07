package halima.idouaksim.transferservice.query.controllers;

import halima.idouaksim.transferservice.query.entities.Transfer;
import halima.idouaksim.transferservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Transfer>>
    getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(
                        Transfer.class
                )
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Transfer>>
    getTransferById(
            @PathVariable String id
    ) {

        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(
                        Transfer.class
                )

        ).thenApply(transfer -> {

            if (transfer == null) {

                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(transfer);
        });
    }

    @GetMapping("/beneficiary/{beneficiaryId}")
    public CompletableFuture<List<Transfer>>
    getTransfersByBeneficiary(
            @PathVariable String beneficiaryId
    ) {

        return queryGateway.query(
                new GetTransfersByBeneficiaryQuery(
                        beneficiaryId
                ),
                ResponseTypes.multipleInstancesOf(
                        Transfer.class
                )
        );
    }
}