package com.mundial.app.Repositorio;

import com.mundial.app.Entidades.Competicion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CompeticionRepositorio extends MongoRepository<Competicion, String> {
    List<Competicion> findByEstado(String estado);
    List<Competicion> findByTemporada(String temporada);
}
