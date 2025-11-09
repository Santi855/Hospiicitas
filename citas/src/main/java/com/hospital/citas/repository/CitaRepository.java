package com.hospital.citas.repository;

import com.hospital.citas.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.time.LocalDate;
import java.time.LocalTime;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    boolean existsByDoctor_IdDoctorAndFechaCitaAndHoraCita(
            Integer idDoctor,
            LocalDate fecha,
            LocalTime hora
    );
}