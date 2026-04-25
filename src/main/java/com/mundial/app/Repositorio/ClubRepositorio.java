package com.mundial.app.Repositorio;

import com.mundial.app.Entidades.Club;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClubRepositorio extends MongoRepository<Club, String> {
    List<Club> findByNombreContainingIgnoreCase(String nombre);
    List<Club> findByAsociacionId(String asociacionId);
}
