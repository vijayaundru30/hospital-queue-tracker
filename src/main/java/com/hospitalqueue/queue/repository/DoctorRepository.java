package com.hospitalqueue.queue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalqueue.queue.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByHospitalId(Long hospitalId);

    Optional<Doctor> findByIdAndHospitalId(Long id, Long hospitalId);
}