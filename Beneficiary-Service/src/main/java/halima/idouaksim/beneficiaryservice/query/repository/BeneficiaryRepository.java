package halima.idouaksim.beneficiaryservice.query.repository;

import halima.idouaksim.beneficiaryservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {
}