package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import com.project.back_end.repo.AppointmentRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Transactional
    public int bookAppointment(Appointment appointment) {
        try {
            appointmentRepository.save(appointment);
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    @Transactional
    public String updateAppointment(Appointment updated, Long patientId) {
        Appointment existing = appointmentRepository.findById(updated.getId()).orElse(null);
        if (existing == null) return "Appointment not found";
        if (!existing.getPatient().getId().equals(patientId)) return "Not your appointment";
        if (existing.getStatus() != 0) return "Appointment cannot be changed";

        LocalDateTime time = updated.getAppointmentTime();
        boolean taken = appointmentRepository
                .findByDoctorIdAndAppointmentTimeBetween(
                        updated.getDoctor().getId(), time.minusMinutes(59), time.plusMinutes(59))
                .stream()
                .anyMatch(a -> !a.getId().equals(updated.getId()));
        if (taken) return "Doctor is not available at that time";

        existing.setDoctor(updated.getDoctor());
        existing.setAppointmentTime(time);
        appointmentRepository.save(existing);
        return "Appointment updated";
    }

    @Transactional
    public String cancelAppointment(long id, Long patientId) {
        Appointment existing = appointmentRepository.findById(id).orElse(null);
        if (existing == null) return "Appointment not found";
        if (!existing.getPatient().getId().equals(patientId)) return "Not your appointment";
        appointmentRepository.delete(existing);
        return "Appointment cancelled";
    }

    @Transactional
    public List<Appointment> getAppointments(Long doctorId, LocalDate date, String patientName) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);
        if (patientName == null || patientName.isBlank() || patientName.equals("null")) {
            return appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(doctorId, start, end);
        }
        return appointmentRepository
                .findByDoctorIdAndPatient_NameContainingIgnoreCaseAndAppointmentTimeBetween(
                        doctorId, patientName, start, end);
    }

    @Transactional
    public void changeStatus(long id, int status) {
        appointmentRepository.updateStatus(status, id);
    }
}
