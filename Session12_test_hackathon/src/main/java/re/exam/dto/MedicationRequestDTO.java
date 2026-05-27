package re.exam.dto;

import re.exam.enums.MedicationStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MedicationRequestDTO {
    @NotBlank(message = "Tên thuốc không được để trống")
    private String name;

    @NotBlank(message = "Nhà sản xuất không được để trống")
    private String manufacturer;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "0.01", message = "Giá phải lớn hơn 0")
    private Double price;

    private MedicationStatus status;
}
