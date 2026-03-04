package com.example.demo.controller;

import com.example.demo.model.Genero;
import com.example.demo.model.Videojuego;
import com.example.demo.service.VideojuegoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    private final VideojuegoService service;

    public VideojuegoController(VideojuegoService service) {
        this.service = service;
    }


    @GetMapping
    public List<Videojuego> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Videojuego crear(@RequestBody Videojuego v) {
        return service.guardarVideojuego(v);
    }

    @GetMapping("/{id}")
    public Videojuego obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // PATCH para descuento
    @PatchMapping("/{id}/descuento")
    public Videojuego aplicarDescuento(@PathVariable Long id, @RequestParam Double porcentaje) {
        return service.aplicarDescuento(id, porcentaje);
    }

    @GetMapping("/rango-precio")
    public List<Videojuego> buscarPorPrecio(@RequestParam Double min, @RequestParam Double max) {
        return service.listarPorRango(min, max);
    }

    @GetMapping("/titulo")
    public List<Videojuego> buscarPorTitulo(@RequestParam String titulo) {
        return service.listarPorTitulo(titulo);
    }

    @GetMapping("/genero")
    public List<Videojuego> buscarPorGenero(@RequestParam Genero genero) {
        return service.listarPorGenero(genero);
    }

    @PutMapping("/{id}")
    public Videojuego actualizar(@PathVariable Long id, @RequestBody Videojuego videojuego) {

        videojuego.setId(id);
        return service.actualizarVideojuego(videojuego);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarVideojuego(id);
    }

}
