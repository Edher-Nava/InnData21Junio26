package com.inndata021.ejercicio1.repository;

import com.inndata021.ejercicio1.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartamentoRepository extends JpaRepository<Departamento, Integer> {
    public List<Departamento> findByPrecioLessThan(Double precio);
    // Método personalizado que diga qué departamentos tienen más de 200m2 pero valen menos de 5000
    public List<Departamento> findByPrecioLessThanAndM2GreaterThan(Double precio, Integer m2);

    // Método con query
    @Query(value = "select * from departamento where precio >= : precio and activo =: activo", nativeQuery = true)
    public List<Departamento> precioActivo(Double precio, Boolean activo);
}
