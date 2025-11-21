package com.Hospital.HMS.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name="appointment")
@NoArgsConstructor
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;
    private String issue;
    private String status;
    private String doctor;
    private String Appointment;
    private String date;
    private String time;
    private String amount;
}
