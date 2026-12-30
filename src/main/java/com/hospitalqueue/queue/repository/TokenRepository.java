package com.hospitalqueue.queue.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalqueue.queue.model.Token;

public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findByHospitalIdAndDoctorIdAndTokenDateOrderByTokenNumberAsc(
            Long hospitalId, Long doctorId, LocalDate tokenDate);

    Optional<Token> findByHospitalIdAndDoctorIdAndTokenDateAndTokenNumber(
            Long hospitalId, Long doctorId, LocalDate tokenDate, int tokenNumber);

    Optional<Token> findFirstByHospitalIdAndDoctorIdAndTokenDateAndStatus(
            Long hospitalId, Long doctorId, LocalDate tokenDate, String status);

    Optional<Token> findFirstByHospitalIdAndDoctorIdAndTokenDateAndStatusOrderByTokenNumberAsc(
            Long hospitalId, Long doctorId, LocalDate tokenDate, String status);

    long countByHospitalIdAndDoctorIdAndTokenDateAndStatusAndTokenNumberLessThan(
            Long hospitalId, Long doctorId, LocalDate tokenDate, String status, int tokenNumber);

    @Query("select coalesce(max(t.tokenNumber), 0) from Token t "
            + "where t.hospital.id = :hospitalId and t.doctor.id = :doctorId and t.tokenDate = :date")
    int findMaxTokenNumber(Long hospitalId, Long doctorId, LocalDate date);
}