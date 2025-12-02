package com.TIF.TiendaTorres.repository;

import com.TIF.TiendaTorres.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiendaRepository extends JpaRepository<Producto,Long>{
    boolean existsByNombreIgnoreCase(String nombre);
}
