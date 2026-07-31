package com.inndata021.ejercicio1.service;

import com.inndata021.ejercicio1.dto.DepartamentoResponse;
import com.inndata021.ejercicio1.entity.Departamento;

import java.util.List;

public interface IDepartamentoService {
    public List<Departamento> readAll();
    public Departamento readById(Integer id);
    public Departamento create(Departamento departamento);
    public Departamento updateById(Integer id, Departamento departamento);
    // Borrado físico/total
    public String deleteById(Integer id);
    // Borrado lógico/parcial
    public Boolean changeAvailability(Integer id);
    // Métodos personalizados
    // Buscar departamentos que cuesten menos de 4000 pesos
    public List<DepartamentoResponse> departamentosBaratos(Double precio);
    public List<DepartamentoResponse> precioAndM2(Double precio, Integer m2);
    public List<Departamento> precioActivo(Double precio, Boolean activo);
}
