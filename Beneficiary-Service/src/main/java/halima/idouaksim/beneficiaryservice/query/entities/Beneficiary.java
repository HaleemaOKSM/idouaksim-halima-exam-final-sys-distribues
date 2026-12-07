package halima.idouaksim.beneficiaryservice.query.entities;

import halima.idouaksim.beneficiaryservice.enums.PersonType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {

    @Id
    private String id;

    private String firstName;

    private String lastName;

    @Column(nullable = false, length = 24)
    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType type;
}