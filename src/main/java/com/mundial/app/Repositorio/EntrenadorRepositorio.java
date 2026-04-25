package com.mundial.app.Repositorio;

import com.mundial.app.Entidades.Entrenador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EntrenadorRepositorio extends MongoRepository<Entrenador, String> {
    List<Entrenador> findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(String nombre, String apellido);
    List<Entrenador> findByClubId(String clubId);
}
