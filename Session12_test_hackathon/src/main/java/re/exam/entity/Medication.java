package re.exam.entity;

import re.exam.enums.MedicationStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "medications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medication {
    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Long id;

    private String name;
    private String manufacturer;
    private Double price;

    @Enumerated(EnumType.STRING)
    private MedicationStatus status = MedicationStatus.AVAILABLE;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}
