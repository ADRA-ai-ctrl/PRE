package com.Hospital.HMS.repo;

import com.Hospital.HMS.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface appointmentRepo extends JpaRepository<Appointment, Long> {
    List<Appointment> findByStatus(String status);
    List<Appointment> findByDoctor(String doctor);
}
