package com.healthconnect.directory.patient.service;

import com.healthconnect.directory.patient.dto.CreatePatientRequest;
import com.healthconnect.directory.patient.dto.UpdatePatientRequest;

import java.util.UUID;

public interface PatientService {
    UUID createPatient(CreatePatientRequest request);

    CreatePatientRequest getPatient(UUID patientId);

    void updateProfile(UUID patientId, UpdatePatientRequest request);
}
