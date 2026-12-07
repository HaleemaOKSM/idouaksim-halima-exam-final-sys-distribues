package halima.idouaksim.transferservice.query.entities;

import halima.idouaksim.transferservice.enums.*;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transfer {

    @Id
    private String id;

    private String beneficiaryId;

    @Column(length = 24)
    private String sourceRib;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    private String description;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;
}