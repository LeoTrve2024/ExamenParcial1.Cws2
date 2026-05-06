package com.unas.demo1.aplication;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AlumnoService {
   private List<String> alumnos = new ArrayList<>();
    public AlumnoService() {
        alumnos.add("Maria");
        alumnos.add("Pedro");
    }
    public List<String> getAlumnos() {
        return alumnos;
    }
    public void agregar(String nombre) {
        alumnos.add(nombre);
    }
}
