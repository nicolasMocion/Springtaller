package com.example.demo.data;
import com.example.demo.model.Genero;
import com.example.demo.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long>{

    //Derived Query
    List<Videojuego> findByGenero(Genero genero);

    List<Videojuego> findByTituloContainingIgnoreCase(String texto);

    // JPQL Query: Price range
    @Query("select v FROM Videojuego v WHERE v.precio BETWEEN :min AND :max")
    List<Videojuego> findByRangoPrecio(@Param("min") Double min, @Param("max") Double max);

    // Native Query (SQL)
    @Query(value = "SELECT * FROM videojuego ORDER BY fecha_creacion DESC LIMIT 5", nativeQuery = true)
    List<Videojuego> findTop5Recent();
}
