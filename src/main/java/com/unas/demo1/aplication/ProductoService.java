package com.unas.demo1.aplication;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private List<String> productos = new ArrayList<>();

    public ProductoService() {
        productos.add("Laptop");
        productos.add("Teclado");
    }

    public List<String> listar() {
        return productos;
    }

    public void eliminar(String nombre) {
        productos.remove(nombre);
    }
}
