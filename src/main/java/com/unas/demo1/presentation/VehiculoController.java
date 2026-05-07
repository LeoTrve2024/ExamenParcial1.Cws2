package com.unas.demo1.presentation;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unas.demo1.aplication.VehiculoService;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {
    private final VehiculoService service;
    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping
    List<String> listar() {
        return service.listar();
    }
    @PostMapping
    public String agregar(@RequestParam String nombre) {
        service.agregar(nombre);
        return "Vehiculo agregado: " + nombre;
    }
}
