package com.example.hospital.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import com.example.hospital.entity.type.BloodGroupType;

@Entity
@Data
@Getter
@Setter
@Table( name = "patient",
uniqueConstraints = {
    @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
    @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name", "birthDate"})
}, 
indexes = {
    @Index(name = "idx_patient_birth_date", columnList = "birthDate")})

public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "patient_name", nullable = false)
    private String name;
    private LocalDate birthDate;
    private String email;
    private String phone;
    private String gender;

    @Enumerated(EnumType.STRING)
    private BloodGroupType blood_group;
}
