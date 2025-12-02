package com.TIF.TiendaTorres.service;

import com.TIF.TiendaTorres.model.Producto;
import com.TIF.TiendaTorres.repository.TiendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.TIF.TiendaTorres.utils.TextStyle;

import java.util.List;
import java.util.Optional;

@Service
public class TiendaService {

    @Autowired
    private TiendaRepository repo;

    //Traigo todos los productos
    public List<Producto> getAll(){ return repo.findAll();}

    //Traigo un solo producto por id
    public Optional<Producto> getById(Long id){ return repo.findById(id);}

    //Guardo el producto si es que no esta cargado previamente
    public Producto save(Producto p){

        String nombreFormateado=TextStyle.formatearNombreProducto(p.getNombre());

        if(nombreFormateado.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        if(repo.existsByNombreIgnoreCase(nombreFormateado)){
            throw new IllegalArgumentException("El producto con el nombre "+nombreFormateado+" ya esta cargado en la lista");
        }
        p.setNombre(nombreFormateado);

        if (p.getPrecio() < 0) {
            p.setPrecio(0);
        }

        if (p.getCantidad() < 0) {
            p.setCantidad(0);
        }

        return repo.save(p);
    }


    //Actualizo los datos en la bd
    public Producto actualizar(Long id, Producto produc){
        Producto cargado=repo.findById(id)
                .orElseThrow(()->new RuntimeException("Producto NO encontrado"));

        if(produc.getNombre() == null || produc.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        if(produc.getPrecio()<0 || produc.getCantidad()<0){
            throw new IllegalArgumentException("El precio y/o la cantidad de stock no puede ser negativo");
        }

        String newNombre=TextStyle.formatearNombreProducto(produc.getNombre());

        if (!newNombre.equalsIgnoreCase(cargado.getNombre())) {
            if (repo.existsByNombreIgnoreCase(newNombre)) {
                throw new IllegalArgumentException("Ya existe otro producto con ese nombre.");
            }
        }

        cargado.setNombre(TextStyle.formatearNombreProducto(produc.getNombre()));
        cargado.setPrecio(produc.getPrecio());
        cargado.setCantidad(produc.getCantidad());

        return repo.save(cargado);
    }

    //Baja fisica de la base de datos
    public void deleteById(Long id){ repo.deleteById(id);}


}
