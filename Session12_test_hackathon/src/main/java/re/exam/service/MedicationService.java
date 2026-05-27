package re.exam.service;

import re.exam.dto.*;
import re.exam.entity.Medication;
import re.exam.enums.MedicationStatus;
import re.exam.exception.ResourceNotFoundException;
import re.exam.repository.MedicationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MedicationService {

    private final MedicationRepository repository;

    public MedicationService(MedicationRepository repository) {
        this.repository = repository;
    }

    public MedicationResponseDTO create(MedicationRequestDTO dto) {
        Medication med = new Medication();
        med.setName(dto.getName());
        med.setManufacturer(dto.getManufacturer());
        med.setPrice(dto.getPrice());
        med.setStatus(dto.getStatus() != null ? dto.getStatus() : MedicationStatus.AVAILABLE);
        med.setIsDeleted(false);
        return toResponse(repository.save(med));
    }

    public Page<MedicationResponseDTO> getAll(String keyword, Pageable pageable) {
        Page<Medication> page;
        if (keyword != null && !keyword.isBlank()) {
            page = repository.findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndManufacturerContainingIgnoreCase(
                    keyword, keyword, pageable);
        } else {
            page = repository.findByIsDeletedFalse(pageable);
        }
        return page.map(this::toResponse);
    }

    public MedicationResponseDTO update(Long id, MedicationRequestDTO dto) {
        Medication med = findOrThrow(id);
        med.setName(dto.getName());
        med.setManufacturer(dto.getManufacturer());
        med.setPrice(dto.getPrice());
        if (dto.getStatus() != null) med.setStatus(dto.getStatus());
        return toResponse(repository.save(med));
    }

    public MedicationResponseDTO patch(Long id, MedicationPatchDTO dto) {
        Medication med = findOrThrow(id);
        if (dto.getName() != null) med.setName(dto.getName());
        if (dto.getManufacturer() != null) med.setManufacturer(dto.getManufacturer());
        if (dto.getPrice() != null) med.setPrice(dto.getPrice());
        if (dto.getStatus() != null) med.setStatus(dto.getStatus());
        return toResponse(repository.save(med));
    }

    public void delete(Long id) {
        Medication med = findOrThrow(id);
        med.setIsDeleted(true); // Soft Delete
        repository.save(med);
    }

    private Medication findOrThrow(Long id) {
        Medication med = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with id: " + id));
        if (med.getIsDeleted()) {
            throw new ResourceNotFoundException("Medication not found with id: " + id);
        }
        return med;
    }

    private MedicationResponseDTO toResponse(Medication med) {
        MedicationResponseDTO dto = new MedicationResponseDTO();
        dto.setId(med.getId());
        dto.setName(med.getName());
        dto.setManufacturer(med.getManufacturer());
        dto.setPrice(med.getPrice());
        dto.setStatus(med.getStatus());
        return dto;
    }
}

