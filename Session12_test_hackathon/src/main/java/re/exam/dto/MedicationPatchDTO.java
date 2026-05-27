package re.exam.dto;

import re.exam.enums.MedicationStatus;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

@Data
public class MedicationPatchDTO {
    private String name;
    private String manufacturer;

    @DecimalMin(value = "0.01", message = "Giá phải lớn hơn 0")
    private Double price;

    private MedicationStatus status;
}