package com.healthconnect.directory.patient.controller;

import com.healthconnect.directory.patient.dto.CreatePatientRequest;
import com.healthconnect.directory.patient.dto.UpdatePatientRequest;
import com.healthconnect.directory.patient.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private PatientService patientService;

    PatientController(PatientService patientService){
        this.patientService = patientService;
    }

    @PostMapping("/add")
    ResponseEntity<UUID> createPatient(@Valid @RequestBody CreatePatientRequest patientRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body( patientService.createPatient(patientRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreatePatientRequest> getPatient(
            @PathVariable("id") UUID id) {
        return ResponseEntity.ok(patientService.getPatient(id));
    }

    @PutMapping("/{id}/profile")
    public ResponseEntity<Void> updateProfile(
            @PathVariable("id") UUID id,
            @Valid @RequestBody UpdatePatientRequest request) {
        patientService.updateProfile(id, request);
        return ResponseEntity.noContent().build();
    }

}
