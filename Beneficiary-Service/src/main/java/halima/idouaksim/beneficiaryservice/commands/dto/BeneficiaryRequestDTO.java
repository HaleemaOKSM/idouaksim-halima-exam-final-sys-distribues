package halima.idouaksim.beneficiaryservice.commands.dto;

import halima.idouaksim.beneficiaryservice.enums.PersonType;

public record BeneficiaryRequestDTO(
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {
}