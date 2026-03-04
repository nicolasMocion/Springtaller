package com.example.demo.service;
import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.data.DesarrolladoraRepository;
import com.example.demo.data.VideojuegoRepository;
import com.example.demo.model.Genero;
import com.example.demo.model.Videojuego;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepository;
    private final DesarrolladoraRepository desarrolladoraRepository;

    public VideojuegoService(VideojuegoRepository vr, DesarrolladoraRepository dr){
        this.videojuegoRepository = vr;
        this.desarrolladoraRepository = dr;
    }

    public Videojuego guardarVideojuego(Videojuego videojuego){
        // Validaciones
        if (videojuego.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (videojuego.getTitulo() == null || videojuego.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (videojuego.getDesarrolladora() == null ||
                !desarrolladoraRepository.existsById(videojuego.getDesarrolladora().getId())) {
            throw new IllegalArgumentException("La desarrolladora no existe");
        }
        return videojuegoRepository.save(videojuego);
    }

    public Videojuego aplicarDescuento(Long id, Double porcentaje) {
        Videojuego v = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado"));

        double nuevoPrecio = v.getPrecio() - (v.getPrecio() * (porcentaje / 100));
        v.setPrecio(nuevoPrecio);
        return videojuegoRepository.save(v);
    }

    public List<Videojuego> listarTodos() {
        List<Videojuego> juegos = videojuegoRepository.findAll();
        juegos.forEach(j -> j.setPrecioConIva(j.getPrecio() * 1.19));
        return juegos;
    }

    public List<Videojuego> listarPorGenero(Genero genero){
        List<Videojuego> juegos = videojuegoRepository.findByGenero(genero);
        juegos.forEach(j -> j.setPrecioConIva(j.getPrecio() * 1.19));
        return juegos;
    }

    public List<Videojuego> listarPorTitulo(String titulo){
        List<Videojuego> juegos = videojuegoRepository.findByTituloContainingIgnoreCase(titulo);
        juegos.forEach(j -> j.setPrecioConIva(j.getPrecio() * 1.19));
        return juegos;
    }

    public List<Videojuego> listarPorRango(double min, double max){
        List<Videojuego> juegos = videojuegoRepository.findByRangoPrecio(min, max);
        juegos.forEach(j -> j.setPrecioConIva(j.getPrecio() * 1.19));
        return juegos;
    }

    // Método para obtener por ID
    public Videojuego obtenerPorId(Long id) {
        return videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con id: " + id));
    }

    // Método para actualizar (PUT)
    public Videojuego actualizarVideojuego(Videojuego v) {
        // Verificamos que exista antes de actualizar
        if (!videojuegoRepository.existsById(v.getId())) {
            throw new ResourceNotFoundException("No se puede actualizar. Videojuego no encontrado.");
        }
        // Validaciones básicas (puedes reutilizar las de crear)
        if (v.getPrecio() < 0) throw new IllegalArgumentException("El precio no puede ser negativo");

        return videojuegoRepository.save(v);
    }

    // Método para eliminar
    public void eliminarVideojuego(Long id) {
        if (!videojuegoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. ID no existe.");
        }
        videojuegoRepository.deleteById(id);
    }
}

