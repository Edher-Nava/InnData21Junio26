package com.inndata021.ejercicio1.service;

import com.inndata021.ejercicio1.entity.Profesor;

import java.util.List;

public interface IProfesorService {
    public List<Profesor> readAll();
    public Profesor readById(Integer id);
    public Profesor create(Profesor profesor);
    public Profesor updateById(Integer id, Profesor profesor);
    // Borrado físico/total
    //public String deleteById(Integer id);
    // Borrado lógico/parcial
    //public Boolean changeAvailability(Integer id);
}
