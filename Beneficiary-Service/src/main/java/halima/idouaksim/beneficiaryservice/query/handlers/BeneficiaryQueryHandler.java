package halima.idouaksim.beneficiaryservice.query.handlers;

import halima.idouaksim.beneficiaryservice.query.entities.Beneficiary;
import halima.idouaksim.beneficiaryservice.query.queries.*;
import halima.idouaksim.beneficiaryservice.query.repository.BeneficiaryRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    @QueryHandler
    public List<Beneficiary> handle(
            GetAllBeneficiariesQuery query
    ) {

        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Beneficiary handle(
            GetBeneficiaryByIdQuery query
    ) {

        return beneficiaryRepository
                .findById(query.id())
                .orElse(null);
    }
}