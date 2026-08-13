
package com.example.hospital;

import com.example.hospital.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.hospital.Repository.PatientRepository;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;
    @Test
    public void testPatientRepository(){

      Patient p1 = new Patient();
      patientRepository.save(p1);
    }

    @Test
    public void testTransactionMethod() {
        
        Patient patient = patientRepository.findByName("John Doe");
        Patient p1 = patientRepository.findByBirthDateOrEmail(null, null);
        System.out.println(p1);
        System.out.println(patient);
    }
}
