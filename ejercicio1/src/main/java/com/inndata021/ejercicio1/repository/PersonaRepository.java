package com.inndata021.ejercicio1.repository;

import com.inndata021.ejercicio1.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    public List<Persona> findByIdPersonaIs(Integer id);

    //public List<Persona>  findByEdadGreaterThanAndEdadLessThan(Integer edad);

    // Método personalizado que diga qué departamentos tienen más de 200m2 pero valen menos de 5000
    //public List<Departamento> findByPrecioLessThanAndM2GreaterThan(Double precio, Integer m2);

    // Método con query
    @Query(value = "select * from persona where edad >= : and edad <= :", nativeQuery = true)
    public List<Persona> rangoDeEdadAceptable(Integer edad);
    //@Query(value = "select * from departamento where precio >= : precio and activo =: activo", nativeQuery = true)
    //public List<Departamento> precioActivo(Double precio, Boolean activo);
}
