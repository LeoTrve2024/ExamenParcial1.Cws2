package com.unas.demo1.presentation;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unas.demo1.aplication.AlumnoService;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {
    private final AlumnoService service;

    public AlumnoController(AlumnoService service) {
        this.service = service;
    }

    @GetMapping
    public List<String> listar() {
        return service.getAlumnos();
    }

    @PostMapping
    public String agregar(@RequestParam String nombre) {
        service.agregar(nombre);
        return "Alumno agregado: ";
    }

    @GetMapping("/total")
    public String total() {
        return "Total de alumnos: " + service.getAlumnos().size();
    }
}

