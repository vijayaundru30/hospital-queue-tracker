package com.hospitalqueue.queue.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record DoctorRequest(
        @NotBlank String name,
        @NotBlank String specialization,
        @Min(1) @Max(240) int avgConsultMinutes) {
}