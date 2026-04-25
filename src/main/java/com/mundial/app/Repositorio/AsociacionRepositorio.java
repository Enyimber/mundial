package com.mundial.app.Repositorio;

import com.mundial.app.Entidades.Asociacion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AsociacionRepositorio extends MongoRepository<Asociacion, String> {
    List<Asociacion> findByNombreContainingIgnoreCase(String nombre);
    List<Asociacion> findByPais(String pais);
}
