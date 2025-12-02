package com.TIF.TiendaTorres.model;

import com.jayway.jsonpath.internal.function.numeric.Min;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Entity
@Table(name="productos")
@JsonPropertyOrder({"id","nombre","precio","cantidad"})
public class Producto {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String nombre;

    private double precio;

    private int cantidad;

    public Producto(){}

    public Producto(String nombre,double precio,Integer cantidad){
        this.nombre=nombre;
        this.precio=precio;
        this.cantidad=cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

}
