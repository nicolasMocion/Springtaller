package com.example.demo.data;
import com.example.demo.model.Desarrolladora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DesarrolladoraRepository extends JpaRepository<Desarrolladora, Long>{
}
