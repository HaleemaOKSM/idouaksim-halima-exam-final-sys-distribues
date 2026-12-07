package halima.idouaksim.transferservice.commands.controllers;

import halima.idouaksim.transferservice.clients.BeneficiaryRestClient;
import halima.idouaksim.transferservice.commands.commands.*;
import halima.idouaksim.transferservice.commands.dto.*;
import halima.idouaksim.transferservice.models.Beneficiary;

import feign.FeignException;

import lombok.RequiredArgsConstructor;

import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.gateway.CommandGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfer")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    private final BeneficiaryRestClient beneficiaryRestClient;

    @PostMapping("/add")
    public CompletableFuture<String> addTransfer(
            @RequestBody AddTransferRequestDTO request
    ) {

        // Vérifier l'identifiant du bénéficiaire

        if (request.beneficiaryId() == null ||
                request.beneficiaryId().isBlank()) {

            throw new IllegalArgumentException(
                    "Beneficiary ID is required"
            );
        }

        // Vérifier l'existence du bénéficiaire

        Beneficiary beneficiary;

        try {

            beneficiary = beneficiaryRestClient
                    .findBeneficiaryById(
                            request.beneficiaryId()
                    );

        } catch (FeignException.NotFound exception) {

            throw new IllegalArgumentException(
                    "Beneficiary not found"
            );
        }

        if (beneficiary == null) {

            throw new IllegalArgumentException(
                    "Beneficiary not found"
            );
        }

        // Générer l'identifiant

        String id = UUID.randomUUID().toString();

        // Envoyer la commande

        return commandGateway.send(
                new AddTransferCommand(
                        id,
                        request.beneficiaryId(),
                        request.sourceRib(),
                        request.amount(),
                        request.description(),
                        LocalDateTime.now(),
                        request.type()
                )
        );
    }

    @PutMapping("/status/{id}")
    public CompletableFuture<Void> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateTransferStatusRequestDTO request
    ) {

        return commandGateway.send(
                new UpdateTransferStatusCommand(
                        id,
                        request.status()
                )
        );
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
            IllegalStateException.class,
            CommandExecutionException.class
    })
    public ResponseEntity<Map<String, String>> handleException(
            Exception exception
    ) {

        return ResponseEntity.badRequest().body(
                Map.of(
                        "error",
                        exception.getMessage() != null
                                ? exception.getMessage()
                                : "Command rejected"
                )
        );
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, String>> handleFeignException(
            FeignException exception
    ) {

        return ResponseEntity.status(503).body(
                Map.of(
                        "error",
                        "Beneficiary service unavailable"
                )
        );
    }
}