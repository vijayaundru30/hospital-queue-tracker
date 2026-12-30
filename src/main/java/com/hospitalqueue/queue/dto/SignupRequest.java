package com.hospitalqueue.queue.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotBlank String hospitalName,
        @NotBlank @Pattern(regexp = "^[A-Za-z0-9]{3,20}$",
                message = "Hospital code must be 3-20 letters or digits") String hospitalCode,
        @NotBlank String staffName,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, message = "Password must be at least 6 characters") String password) {
}