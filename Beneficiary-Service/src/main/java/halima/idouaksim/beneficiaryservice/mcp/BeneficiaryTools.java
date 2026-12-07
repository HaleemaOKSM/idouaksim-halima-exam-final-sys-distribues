package halima.idouaksim.beneficiaryservice.mcp;

import halima.idouaksim.beneficiaryservice.query.entities.Beneficiary;
import halima.idouaksim.beneficiaryservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryTools {

    private final QueryGateway queryGateway;

    @Tool(
            name = "getAllBeneficiaries",
            description = "Retourner la liste de tous les bénéficiaires"
    )
    public List<Beneficiary> getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(
                        Beneficiary.class
                )
        ).join();
    }

    @Tool(
            name = "getBeneficiaryById",
            description = "Rechercher un bénéficiaire par son identifiant"
    )
    public Beneficiary getBeneficiaryById(
            @ToolParam(description = "Identifiant du bénéficiaire")
            String id
    ) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(
                        Beneficiary.class
                )
        ).join();
    }

    @Tool(
            name = "searchBeneficiaryByName",
            description = "Rechercher les bénéficiaires par nom ou prénom"
    )
    public List<Beneficiary> searchBeneficiaryByName(
            @ToolParam(description = "Nom ou prénom du bénéficiaire")
            String name
    ) {

        return getAllBeneficiaries()
                .stream()
                .filter(b ->

                        (b.getFirstName() != null &&
                                b.getFirstName().toLowerCase()
                                        .contains(name.toLowerCase()))

                                ||

                                (b.getLastName() != null &&
                                        b.getLastName().toLowerCase()
                                                .contains(name.toLowerCase()))

                )
                .toList();
    }

    @Tool(
            name = "countBeneficiaries",
            description = "Retourner le nombre total de bénéficiaires"
    )
    public long countBeneficiaries() {

        return getAllBeneficiaries().size();
    }
}