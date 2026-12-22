package com.project.back_end.services;

import com.project.back_end.models.Prescription;
import com.project.back_end.repo.PrescriptionRepository;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }

    public ResponseEntity<Map<String, Object>> savePrescription(Prescription prescription) {
        try {
            if (!repository.findByAppointmentId(prescription.getAppointmentId()).isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Prescription already exists"));
            }
            repository.save(prescription);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "Prescription saved"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "Could not save prescription"));
        }
    }

    public ResponseEntity<Map<String, Object>> getPrescription(Long appointmentId) {
        try {
            return ResponseEntity.ok(
                    Map.of("prescription", repository.findByAppointmentId(appointmentId)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "Could not fetch prescription"));
        }
    }
}
