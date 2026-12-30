package com.hospitalqueue.queue.dto;

import com.hospitalqueue.queue.model.Token;

public record TokenResponse(Long id, int tokenNumber, String patientName, String phone,
                            String status, Long doctorId, String doctorName) {

    public static TokenResponse from(Token t) {
        return new TokenResponse(t.getId(), t.getTokenNumber(), t.getPatientName(), t.getPhone(),
                t.getStatus(), t.getDoctor().getId(), t.getDoctor().getName());
    }
}