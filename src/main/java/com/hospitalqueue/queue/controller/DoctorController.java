package com.hospitalqueue.queue.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalqueue.queue.dto.DoctorRequest;
import com.hospitalqueue.queue.dto.DoctorResponse;
import com.hospitalqueue.queue.model.Doctor;
import com.hospitalqueue.queue.repository.DoctorRepository;
import com.hospitalqueue.queue.repository.HospitalRepository;
import com.hospitalqueue.queue.security.StaffPrincipal;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;

    public DoctorController(DoctorRepository doctorRepository,
                            HospitalRepository hospitalRepository) {
        this.doctorRepository = doctorRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @GetMapping
    public List<DoctorResponse> list(@AuthenticationPrincipal StaffPrincipal staff) {
        return doctorRepository.findByHospitalId(staff.hospitalId())
                .stream()
                .map(DoctorResponse::from)
                .toList();
    }

    @PostMapping
    public ResponseEntity<DoctorResponse> add(@AuthenticationPrincipal StaffPrincipal staff,
                                              @Valid @RequestBody DoctorRequest request) {
        Doctor doctor = new Doctor(
                hospitalRepository.getReferenceById(staff.hospitalId()),
                request.name(),
                request.specialization(),
                request.avgConsultMinutes());
        Doctor saved = doctorRepository.save(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(DoctorResponse.from(saved));
    }
}