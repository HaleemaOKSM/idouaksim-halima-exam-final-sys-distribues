package halima.idouaksim.beneficiaryservice.query.controllers;

import halima.idouaksim.beneficiaryservice.query.entities.Beneficiary;
import halima.idouaksim.beneficiaryservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>>
    getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(
                        Beneficiary.class
                )
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Beneficiary>>
    getBeneficiaryById(
            @PathVariable String id
    ) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)

        ).thenApply(beneficiary -> {

            if (beneficiary == null) {

                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(beneficiary);
        });
    }
}