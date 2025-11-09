package com.hospital.citas.repository;

import com.hospital.citas.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

    // Método findAll() ya viene incluido

    @Query("SELECT d FROM Doctor d WHERE d.especialidad.id = :idEspecialidad")
    List<Doctor> findByEspecialidad(@Param("idEspecialidad") Integer idEspecialidad);

    @Query("SELECT d FROM Doctor d WHERE d.usuario.nombre LIKE %:nombre% OR d.usuario.apellido LIKE %:nombre%")
    List<Doctor> findByNombre(@Param("nombre") String nombre);
}
