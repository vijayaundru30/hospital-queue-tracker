package com.hospitalqueue.queue.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String specialization;

    @Column(nullable = false)
    private int avgConsultMinutes;

    public Doctor() {
    }

    public Doctor(Hospital hospital, String name, String specialization, int avgConsultMinutes) {
        this.hospital = hospital;
        this.name = name;
        this.specialization = specialization;
        this.avgConsultMinutes = avgConsultMinutes;
    }

    public Long getId() { return id; }

    public Hospital getHospital() { return hospital; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getAvgConsultMinutes() { return avgConsultMinutes; }
    public void setAvgConsultMinutes(int avgConsultMinutes) { this.avgConsultMinutes = avgConsultMinutes; }
}