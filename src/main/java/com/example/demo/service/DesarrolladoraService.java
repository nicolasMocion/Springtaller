package com.example.demo.service;
import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.data.DesarrolladoraRepository;
import com.example.demo.data.VideojuegoRepository;
import com.example.demo.model.Desarrolladora;
import com.example.demo.model.Genero;
import com.example.demo.model.Videojuego;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DesarrolladoraService {

    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    public List<Desarrolladora> listarTodas() {
        return desarrolladoraRepository.findAll();
    }

    public Desarrolladora guardarDesarrolladora(Desarrolladora desarrolladora) {
        // Simple validation: Ensure name is not empty
        if (desarrolladora.getNombre() == null || desarrolladora.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la desarrolladora es obligatorio");
        }
        return desarrolladoraRepository.save(desarrolladora);
    }
}