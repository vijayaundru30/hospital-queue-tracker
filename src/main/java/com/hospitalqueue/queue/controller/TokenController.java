package com.hospitalqueue.queue.controller;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.hospitalqueue.queue.dto.TokenRequest;
import com.hospitalqueue.queue.dto.TokenResponse;
import com.hospitalqueue.queue.model.Doctor;
import com.hospitalqueue.queue.model.Token;
import com.hospitalqueue.queue.repository.DoctorRepository;
import com.hospitalqueue.queue.repository.HospitalRepository;
import com.hospitalqueue.queue.repository.TokenRepository;
import com.hospitalqueue.queue.security.StaffPrincipal;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    private final TokenRepository tokenRepository;
    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;

    public TokenController(TokenRepository tokenRepository,
                           DoctorRepository doctorRepository,
                           HospitalRepository hospitalRepository) {
        this.tokenRepository = tokenRepository;
        this.doctorRepository = doctorRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<TokenResponse> generate(@AuthenticationPrincipal StaffPrincipal staff,
                                                  @Valid @RequestBody TokenRequest request) {
        Doctor doctor = doctorRepository
                .findByIdAndHospitalId(request.doctorId(), staff.hospitalId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));

        LocalDate today = LocalDate.now();
        int next = tokenRepository.findMaxTokenNumber(staff.hospitalId(), doctor.getId(), today) + 1;

        Token token = new Token(
                hospitalRepository.getReferenceById(staff.hospitalId()),
                doctor, next, request.patientName(), request.phone());
        Token saved = tokenRepository.save(token);

        return ResponseEntity.status(HttpStatus.CREATED).body(TokenResponse.from(saved));
    }
}