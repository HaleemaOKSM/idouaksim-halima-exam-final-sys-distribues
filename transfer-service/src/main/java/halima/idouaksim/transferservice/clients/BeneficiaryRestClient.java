package halima.idouaksim.transferservice.clients;

import halima.idouaksim.transferservice.models.Beneficiary;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "beneficiary-service"
)
public interface BeneficiaryRestClient {

    @GetMapping("/query/beneficiaries/{id}")
    Beneficiary findBeneficiaryById(
            @PathVariable("id") String id
    );
}