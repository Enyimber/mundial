package com.mundial.app.Repositorio;

import com.mundial.app.Entidades.Jugador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JugadorRepositorio extends MongoRepository<Jugador, String> {
    List<Jugador> findByClubId(String clubId);
    List<Jugador> findByPosicion(String posicion);
    List<Jugador> findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(String nombre, String apellido);
}
