package re.exam.repository;

import re.exam.entity.Medication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    Page<Medication> findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndManufacturerContainingIgnoreCase(
            String name, String manufacturer, Pageable pageable);

    Page<Medication> findByIsDeletedFalse(Pageable pageable);
}
