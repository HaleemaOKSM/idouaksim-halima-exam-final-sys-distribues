package halima.idouaksim.beneficiaryservice.events;

import halima.idouaksim.beneficiaryservice.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id,
        String firstName,
        String lastName,
        String rib,
        PersonType type
) {
}