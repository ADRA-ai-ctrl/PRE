package com.Hospital.HMS.repo;

import com.Hospital.HMS.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface patientRepo extends JpaRepository<Patient, Long> {
}
