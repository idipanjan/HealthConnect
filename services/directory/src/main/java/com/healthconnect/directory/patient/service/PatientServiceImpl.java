package com.healthconnect.directory.patient.service;

import com.healthconnect.directory.patient.dto.CreatePatientRequest;
import com.healthconnect.directory.patient.dto.UpdatePatientRequest;
import com.healthconnect.directory.patient.entity.Patient;
import com.healthconnect.directory.patient.exception.PatientNotFoundException;
import com.healthconnect.directory.patient.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class PatientServiceImpl implements PatientService{

    private PatientRepository patientRepository;

    PatientServiceImpl(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }

    @Override
    public UUID createPatient(CreatePatientRequest request){
        String normalizedEmail = request.email().toLowerCase(Locale.ROOT);
        Patient patient = new Patient(request.name(), normalizedEmail, request.phone());
        return patientRepository.save(patient).getId();
    }

    @Override
    public CreatePatientRequest getPatient(UUID patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(patientId));

        return new CreatePatientRequest(
                patient.getName(),
                patient.getEmail(),
                patient.getPhone()
        );
    }

    @Override
    @Transactional
    public void updateProfile(UUID patientId, UpdatePatientRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(patientId));
        patient.updateProfile(request.name(), request.phone());
    }
}
