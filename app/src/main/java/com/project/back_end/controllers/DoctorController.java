package com.project.back_end.controllers;

import com.project.back_end.DTO.Login;
import com.project.back_end.models.Doctor;
import com.project.back_end.services.DoctorService;
import com.project.back_end.services.TokenService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.path}doctor")
public class DoctorController {

    private final DoctorService doctorService;
    private final TokenService tokenService;

    public DoctorController(DoctorService doctorService, TokenService tokenService) {
        this.doctorService = doctorService;
        this.tokenService = tokenService;
    }

    @GetMapping("/availability/{user}/{doctorId}/{date}/{token}")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @PathVariable String user,
            @PathVariable Long doctorId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @PathVariable String token) {
        if (!tokenService.validateToken(token, user)) return unauthorized();
        return ResponseEntity.ok(Map.of(
                "availability", doctorService.getDoctorAvailability(doctorId, date)));
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getDoctor() {
        return ResponseEntity.ok(Map.of("doctors", doctorService.getDoctors()));
    }

    @PostMapping("/{token}")
    public ResponseEntity<Map<String, Object>> saveDoctor(
            @Valid @RequestBody Doctor doctor, @PathVariable String token) {
        if (!tokenService.validateToken(token, "admin")) return unauthorized();
        int result = doctorService.saveDoctor(doctor);
        if (result == 1) return message(HttpStatus.CREATED, "Doctor added");
        if (result == -1) return message(HttpStatus.CONFLICT, "Doctor already exists");
        return message(HttpStatus.INTERNAL_SERVER_ERROR, "Could not add doctor");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> doctorLogin(@RequestBody Login login) {
        return doctorService.validateDoctor(login);
    }

    @PutMapping("/{token}")
    public ResponseEntity<Map<String, Object>> updateDoctor(
            @Valid @RequestBody Doctor doctor, @PathVariable String token) {
        if (!tokenService.validateToken(token, "admin")) return unauthorized();
        int result = doctorService.updateDoctor(doctor);
        if (result == 1) return message(HttpStatus.OK, "Doctor updated");
        if (result == -1) return message(HttpStatus.NOT_FOUND, "Doctor not found");
        return message(HttpStatus.INTERNAL_SERVER_ERROR, "Could not update doctor");
    }

    @DeleteMapping("/{id}/{token}")
    public ResponseEntity<Map<String, Object>> deleteDoctor(
            @PathVariable long id, @PathVariable String token) {
        if (!tokenService.validateToken(token, "admin")) return unauthorized();
        if (doctorService.deleteDoctor(id) == 1) return message(HttpStatus.OK, "Doctor deleted");
        return message(HttpStatus.NOT_FOUND, "Doctor not found");
    }

    // Send "null" for any filter you want to skip
    @GetMapping("/filter/{name}/{time}/{speciality}")
    public ResponseEntity<Map<String, Object>> filter(
            @PathVariable String name,
            @PathVariable String time,
            @PathVariable String speciality) {
        List<Doctor> doctors = name.equals("null")
                ? doctorService.getDoctors()
                : doctorService.findDoctorByName(name);
        if (!speciality.equals("null")) {
            doctors = doctors.stream()
                    .filter(d -> d.getSpecialty().equalsIgnoreCase(speciality))
                    .toList();
        }
        if (!time.equals("null")) {
            doctors = doctorService.filterDoctorByTime(doctors, time);
        }
        return ResponseEntity.ok(Map.of("doctors", doctors));
    }

    private ResponseEntity<Map<String, Object>> unauthorized() {
        return message(HttpStatus.UNAUTHORIZED, "Invalid or expired token");
    }

    private ResponseEntity<Map<String, Object>> message(HttpStatus status, String text) {
        return ResponseEntity.status(status).body(Map.of("message", text));
    }
}
