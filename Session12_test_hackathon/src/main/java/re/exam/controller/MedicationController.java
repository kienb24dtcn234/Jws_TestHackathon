package re.exam.controller;

import re.exam.dto.*;
import re.exam.service.MedicationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/medications")
public class MedicationController {

    private final MedicationService service;

    public MedicationController(MedicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MedicationResponseDTO> create(@Valid @RequestBody MedicationRequestDTO dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<MedicationResponseDTO>> getAll(
            @RequestParam(required = false) String keyword,
            Pageable pageable) {
        return ResponseEntity.ok(service.getAll(keyword, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicationResponseDTO> update(@PathVariable Long id,
                                                        @Valid @RequestBody MedicationRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MedicationResponseDTO> patch(@PathVariable Long id,
                                                       @Valid @RequestBody MedicationPatchDTO dto) {
        return ResponseEntity.ok(service.patch(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
