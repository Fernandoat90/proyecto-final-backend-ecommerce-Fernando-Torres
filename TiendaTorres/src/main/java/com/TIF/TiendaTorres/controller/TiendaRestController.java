package com.TIF.TiendaTorres.controller;

import com.TIF.TiendaTorres.model.Producto;
import com.TIF.TiendaTorres.service.TiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tiendaApi")
public class TiendaRestController {

    @Autowired
    private TiendaService service;

    @GetMapping("/all")
    public List<Producto> listar(){return service.getAll();}


    @GetMapping("/prod/{id}")
    public Producto UnDatoProducto(@PathVariable Long id){
        return service.getById(id).orElseThrow(RuntimeException::new);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Producto p){
        try{
            Producto nuevoProd=service.save(p);
            return ResponseEntity
                    .ok(nuevoProd);
        }
        catch(IllegalArgumentException e){
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }catch(RuntimeException e){
            return ResponseEntity
                    .status(500)
                    .body("Error interno del servidor: " + e.getMessage());
        }
    }

    @PutMapping("/modif/{id}")
    public ResponseEntity<?> updateProducto(@PathVariable Long id,@RequestBody Producto prod){
        try{
            Producto actualizado= service.actualizar(id,prod);
            return ResponseEntity
                    .ok(actualizado);
        }catch(IllegalArgumentException e){
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }catch(RuntimeException e){
            return ResponseEntity
                    .status(404)
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public void borrar(@PathVariable Long id){service.deleteById(id);}



}
