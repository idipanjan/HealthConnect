package com.healthconnect.directory.patient.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdatePatientRequest(
        @NotBlank(message = "Name is required") String name,
        String phone
) {}
