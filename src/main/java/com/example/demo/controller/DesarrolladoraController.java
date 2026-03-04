package com.example.demo.controller;

import com.example.demo.model.Desarrolladora;
import com.example.demo.model.Genero;
import com.example.demo.model.Videojuego;
import com.example.demo.service.DesarrolladoraService;
import com.example.demo.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    @Autowired
    private DesarrolladoraService service;

    @GetMapping
    public List<Desarrolladora> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Desarrolladora crear(@RequestBody Desarrolladora desarrolladora) {
        return service.guardarDesarrolladora(desarrolladora);
    }
}