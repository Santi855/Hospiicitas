package com.hospital.citas.controller;
import com.hospital.citas.model.*;
import com.hospital.citas.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/Paciente")
public class PacienteHomeController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private EspecialidadService especialidadService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private CitaService citaService;

    @Autowired
    private ConsultorioService consultorioService;

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/home")
    public String mostrarHome(Model model) {
        model.addAttribute("especialidades", especialidadService.findAll());
        model.addAttribute("doctores", doctorService.findAll());
        return "Paciente/home"; // → templates/Paciente/home.html
    }

    @PostMapping("/agendar")
    public String agendarCita(
            @RequestParam("especialidad") Integer idEspecialidad,
            @RequestParam("doctor") Integer idDoctor,
            @RequestParam("fecha") String fecha,
            @RequestParam("hora") String hora,
            HttpSession session,
            Model model) {
        Usuario usuarioActual = usuarioService.obtenerUsuarioActual(session);
        Paciente paciente = pacienteService.buscarPorUsuario(usuarioActual);

        try {
            Especialidad especialidad = especialidadService.buscarPorId(idEspecialidad);
            Doctor doctor = doctorService.buscarPorId(idDoctor);
            Consultorio consultorio = consultorioService.obtenerConsultorioPorDoctor(idDoctor);


            Cita cita = new Cita();
            cita.setPaciente(paciente);
            cita.setDoctor(doctor);
            cita.setEspecialidad(especialidad);
            cita.setConsultorio(consultorio);
            cita.setFechaCita(LocalDate.parse(fecha));
            cita.setHoraCita(LocalTime.parse(hora));
            cita.setEstatus("Agendada");

            // 🔹 Guardar en la base
            citaService.guardarCita(cita);

            model.addAttribute("mensaje", "✅ Cita agendada correctamente");
            model.addAttribute("especialidades", especialidadService.findAll());
            model.addAttribute("doctores", doctorService.findAll());
            return "Paciente/home";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "❌ Error al agendar la cita: " + e.getMessage());
            model.addAttribute("especialidades", especialidadService.findAll());
            model.addAttribute("doctores", doctorService.findAll());
            return "Paciente/home";
        }
    }
}