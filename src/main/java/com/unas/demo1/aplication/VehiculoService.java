package com.unas.demo1.aplication;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class VehiculoService {
    private List<String> vehiculos= new ArrayList<>();  
    public VehiculoService() {
        vehiculos.add("Nissan");
        vehiculos.add("Toyota");
    }
    public List<String> listar() {
        return vehiculos;
    }
    public void agregar(String nombre) {
        vehiculos.add(nombre);
    }
}
