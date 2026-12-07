package halima.idouaksim.beneficiaryservice.commands.controllers;

import halima.idouaksim.beneficiaryservice.commands.commands.*;
import halima.idouaksim.beneficiaryservice.commands.dto.BeneficiaryRequestDTO;

import lombok.RequiredArgsConstructor;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.commandhandling.CommandExecutionException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiary")
@RequiredArgsConstructor
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/add")
    public CompletableFuture<String> addBeneficiary(
            @RequestBody BeneficiaryRequestDTO request
    ) {

        String id = UUID.randomUUID().toString();

        return commandGateway.send(
                new AddBeneficiaryCommand(
                        id,
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.type()
                )
        );
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<Void> updateBeneficiary(
            @PathVariable String id,
            @RequestBody BeneficiaryRequestDTO request
    ) {

        return commandGateway.send(
                new UpdateBeneficiaryCommand(
                        id,
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.type()
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<Void> deleteBeneficiary(
            @PathVariable String id
    ) {

        return commandGateway.send(
                new DeleteBeneficiaryCommand(id)
        );
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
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
}