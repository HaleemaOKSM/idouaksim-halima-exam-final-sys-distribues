package halima.idouaksim.transferservice.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {

    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private String type;
}