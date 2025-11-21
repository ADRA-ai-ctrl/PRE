package com.Hospital.HMS.controller;

import com.Hospital.HMS.model.Appointment;
import com.Hospital.HMS.repo.appointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private appointmentRepo appointmentRepository;

    // Create a new appointment
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        try {
            Appointment savedAppointment = appointmentRepository.save(appointment);
            return ResponseEntity.ok(savedAppointment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Get all appointments
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentRepository.findAll());
    }

    // Get a single appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        return appointment.map(ResponseEntity::ok)
                         .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an appointment
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable Long id, 
            @RequestBody Appointment appointmentDetails) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointment.setName(appointmentDetails.getName());
                    appointment.setPhone(appointmentDetails.getPhone());
                    appointment.setIssue(appointmentDetails.getIssue());
                    appointment.setStatus(appointmentDetails.getStatus());
                    appointment.setDoctor(appointmentDetails.getDoctor());
                    appointment.setDate(appointmentDetails.getDate());
                    appointment.setAppointment(appointmentDetails.getAppointment());
                    appointment.setTime(appointmentDetails.getTime());
                    appointment.setAmount(appointmentDetails.getAmount());
                    
                    Appointment updatedAppointment = appointmentRepository.save(appointment);
                    return ResponseEntity.ok(updatedAppointment);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete an appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable Long id) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointmentRepository.delete(appointment);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get appointments by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable String status) {
        List<Appointment> appointments = appointmentRepository.findByStatus(status);
        return ResponseEntity.ok(appointments);
    }

    // Get appointments by doctor
    @GetMapping("/doctor/{doctor}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(@PathVariable String doctor) {
        List<Appointment> appointments = appointmentRepository.findByDoctor(doctor);
        return ResponseEntity.ok(appointments);
    }
}
