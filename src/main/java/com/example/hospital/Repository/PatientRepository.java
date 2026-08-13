package com.example.hospital.Repository;
import java.time.*;
import com.example.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);
    // You can add custom query methods later if needed
    Patient findByBirthDateOrEmail(LocalDate birthDate, String email);
}
