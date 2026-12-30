package com.hospitalqueue.queue.dto;

import com.hospitalqueue.queue.model.Doctor;

public record DoctorResponse(Long id, String name, String specialization, int avgConsultMinutes) {

    public static DoctorResponse from(Doctor d) {
        return new DoctorResponse(d.getId(), d.getName(), d.getSpecialization(), d.getAvgConsultMinutes());
    }
}