package com.hospitalqueue.queue.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.hospitalqueue.queue.dto.LoginRequest;
import com.hospitalqueue.queue.dto.SignupRequest;
import com.hospitalqueue.queue.model.Hospital;
import com.hospitalqueue.queue.model.Staff;
import com.hospitalqueue.queue.repository.HospitalRepository;
import com.hospitalqueue.queue.repository.StaffRepository;
import com.hospitalqueue.queue.security.JwtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final HospitalRepository hospitalRepository;
    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(HospitalRepository hospitalRepository,
                          StaffRepository staffRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.hospitalRepository = hospitalRepository;
        this.staffRepository = staffRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/signup")
    @Transactional
    public ResponseEntity<Map<String, Object>> signup(@Valid @RequestBody SignupRequest request) {
        String code = request.hospitalCode().toUpperCase();
        String email = request.email().toLowerCase();

        if (hospitalRepository.existsByHospitalCode(code)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Hospital code already taken");
        }
        if (staffRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        Hospital hospital = hospitalRepository.save(new Hospital(request.hospitalName(), code));

        Staff admin = new Staff(hospital, request.staffName(), email,
                passwordEncoder.encode(request.password()), "ADMIN");
        staffRepository.save(admin);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Hospital registered",
                "hospitalCode", hospital.getHospitalCode()));
    }

    @PostMapping("/login")
    @Transactional(readOnly = true)
    public Map<String, Object> login(@Valid @RequestBody LoginRequest request) {
        Staff staff = staffRepository.findByEmail(request.email().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), staff.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(staff);
        return Map.of(
                "token", token,
                "name", staff.getName(),
                "role", staff.getRole(),
                "hospitalCode", staff.getHospital().getHospitalCode());
    }
}