package com.inndata021.ejercicio1.service;

import com.inndata021.ejercicio1.entity.Estudiante;

import java.util.List;

public interface IEstudianteService {
    public List<Estudiante> readAll();
    public Estudiante readById(Integer id);
    public Estudiante create(Estudiante estudiante);
    public Estudiante updateById(Integer id, Estudiante estudiante);
    // Borrado físico/total
    //public String deleteById(Integer id);
    // Borrado lógico/parcial
    //public Boolean changeAvailability(Integer id);
}
