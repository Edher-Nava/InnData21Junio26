package com.inndata021.ejercicio1.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Anotaciones lombok para constructores, getters y setters
@AllArgsConstructor // Para contructor con todos los atributos
@NoArgsConstructor // Para constructor vacio
@Data // Para Getters & Setters

@Entity
@Table(name = "departamento")
public class Departamento {
    // Llave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "m2")
    private Integer m2;

    @Column(name = "precio")
    private Double precio;

    @Column(name = "disponibilidad")
    private Boolean disponibilidad;

    // Constructores
    /*public Departamento(Integer id, Integer m2, Double precio, Boolean disponibilidad) {
        this.id = id;
        this.m2 = m2;
        this.precio = precio;
        this.disponibilidad = disponibilidad;
    }

    public Departamento() {
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getM2() {
        return m2;
    }

    public void setM2(Integer m2) {
        this.m2 = m2;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Boolean getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(Boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }*/
}
