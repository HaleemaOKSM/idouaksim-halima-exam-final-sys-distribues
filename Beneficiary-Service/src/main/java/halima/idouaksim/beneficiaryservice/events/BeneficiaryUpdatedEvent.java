package halima.idouaksim.beneficiaryservice.events;

import halima.idouaksim.beneficiaryservice.enums.PersonType;

public record BeneficiaryUpdatedEvent(
        String id,
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {
}