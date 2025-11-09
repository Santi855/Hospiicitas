package com.hospital.citas.service;


import com.hospital.citas.model.Cita;
import com.hospital.citas.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class    CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public void guardarCita(Cita cita) {
        citaRepository.save(cita);
    }

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }

    public Cita buscarPorId(Integer id) {
        return citaRepository.findById(id).orElse(null);
    }

    public void eliminarCita(Integer id) {
        citaRepository.deleteById(id);
    }
}
