package com.project.back_end.services;

import com.project.back_end.DTO.Login;
import com.project.back_end.models.Doctor;
import com.project.back_end.repo.AppointmentRepository;
import com.project.back_end.repo.DoctorRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.hibernate.Hibernate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final TokenService tokenService;

    public DoctorService(DoctorRepository doctorRepository,
                         AppointmentRepository appointmentRepository,
                         TokenService tokenService) {
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
        this.tokenService = tokenService;
    }

    @Transactional
    public List<String> getDoctorAvailability(Long doctorId, LocalDate date) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        if (doctor == null) return List.of();

        List<LocalTime> booked = appointmentRepository
                .findByDoctorIdAndAppointmentTimeBetween(
                        doctorId, date.atStartOfDay(), date.atTime(LocalTime.MAX))
                .stream()
                .map(a -> a.getAppointmentTime().toLocalTime())
                .collect(Collectors.toList());

        return doctor.getAvailableTimes().stream()
                .filter(slot -> !booked.contains(startOf(slot)))
                .collect(Collectors.toList());
    }

    public int saveDoctor(Doctor doctor) {
        try {
            if (doctorRepository.findByEmail(doctor.getEmail()) != null) return -1;
            doctorRepository.save(doctor);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    public int updateDoctor(Doctor doctor) {
        try {
            if (!doctorRepository.existsById(doctor.getId())) return -1;
            doctorRepository.save(doctor);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    @Transactional
    public List<Doctor> getDoctors() {
        return load(doctorRepository.findAll());
    }

    @Transactional
    public int deleteDoctor(long id) {
        if (!doctorRepository.existsById(id)) return -1;
        appointmentRepository.deleteAllByDoctorId(id);
        doctorRepository.deleteById(id);
        return 1;
    }

    public ResponseEntity<Map<String, String>> validateDoctor(Login login) {
        Doctor doctor = doctorRepository.findByEmail(login.getEmail());
        if (doctor == null || !doctor.getPassword().equals(login.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password"));
        }
        return ResponseEntity.ok(Map.of(
                "token", tokenService.generateToken(doctor.getEmail()),
                "message", "Login successful"));
    }

    @Transactional
    public List<Doctor> findDoctorByName(String name) {
        return load(doctorRepository.findByNameLike(name));
    }

    @Transactional
    public List<Doctor> filterDoctorsByNameSpecilityandTime(String name, String specialty, String period) {
        return filterDoctorByTime(filterDoctorByNameAndSpecility(name, specialty), period);
    }

    public List<Doctor> filterDoctorByTime(List<Doctor> doctors, String period) {
        return doctors.stream()
                .filter(d -> d.getAvailableTimes().stream()
                        .anyMatch(slot -> (startOf(slot).getHour() < 12) == period.equalsIgnoreCase("AM")))
                .collect(Collectors.toList());
    }

    @Transactional
    public List<Doctor> filterDoctorByNameAndTime(String name, String period) {
        return filterDoctorByTime(findDoctorByName(name), period);
    }

    @Transactional
    public List<Doctor> filterDoctorByNameAndSpecility(String name, String specialty) {
        return load(doctorRepository.findByNameContainingIgnoreCaseAndSpecialtyIgnoreCase(name, specialty));
    }

    @Transactional
    public List<Doctor> filterDoctorByTimeAndSpecility(String specialty, String period) {
        return filterDoctorByTime(filterDoctorBySpecility(specialty), period);
    }

    @Transactional
    public List<Doctor> filterDoctorBySpecility(String specialty) {
        return load(doctorRepository.findBySpecialtyIgnoreCase(specialty));
    }

    @Transactional
    public List<Doctor> filterDoctorsByTime(String period) {
        return filterDoctorByTime(getDoctors(), period);
    }

    // Reads the start time from a slot such as "09:00-10:00"
    private LocalTime startOf(String slot) {
        return LocalTime.parse(slot.split("-")[0].trim());
    }

    // Loads the time slots while the database session is still open
    private List<Doctor> load(List<Doctor> doctors) {
        doctors.forEach(d -> Hibernate.initialize(d.getAvailableTimes()));
        return doctors;
    }
}
