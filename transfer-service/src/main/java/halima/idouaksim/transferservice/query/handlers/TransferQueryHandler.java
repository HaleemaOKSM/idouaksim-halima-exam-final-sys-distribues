package halima.idouaksim.transferservice.query.handlers;

import halima.idouaksim.transferservice.query.entities.Transfer;
import halima.idouaksim.transferservice.query.queries.*;
import halima.idouaksim.transferservice.query.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferRepository transferRepository;

    @QueryHandler
    public List<Transfer> handle(
            GetAllTransfersQuery query
    ) {

        return transferRepository.findAll();
    }

    @QueryHandler
    public Transfer handle(
            GetTransferByIdQuery query
    ) {

        return transferRepository
                .findById(query.id())
                .orElse(null);
    }

    @QueryHandler
    public List<Transfer> handle(
            GetTransfersByBeneficiaryQuery query
    ) {

        return transferRepository
                .findByBeneficiaryId(
                        query.beneficiaryId()
                );
    }
}