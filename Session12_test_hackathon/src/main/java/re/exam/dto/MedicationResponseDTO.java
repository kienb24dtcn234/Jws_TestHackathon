package re.exam.dto;

import re.exam.enums.MedicationStatus;
import lombok.Data;

@Data
public class MedicationResponseDTO {
    private Long id;
    private String name;
    private String manufacturer;
    private Double price;
    private MedicationStatus status;
}

